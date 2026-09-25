package kg.borbuev.jobsearch2.controller;

import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.model.Message;
import kg.borbuev.jobsearch2.model.RespondedApplicant;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.repository.MessageRepository;
import kg.borbuev.jobsearch2.repository.ResponseRepository;
import kg.borbuev.jobsearch2.repository.UserRepository;
import kg.borbuev.jobsearch2.service.ResponseService;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/responses")
@RequiredArgsConstructor
public class ResponseViewController {

    private final ResponseService responseService;
    private final VacancyService vacancyService;
    private final UserService userService;
    private final ResponseRepository responseRepository;
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    @GetMapping("/company")
    public String showCompanyResponses(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/auth/login";
        }

        UserDto company = userService.getByEmail(principal.getName());
        model.addAttribute("user", company);

        List<Map<String, Object>> vacancyApplicantsList = new ArrayList<>();
        List<VacancyDto> companyVacancies = vacancyService.getByAuthorId(company.getId(), 0, 100).getContent();

        for (VacancyDto vacancy : companyVacancies) {
            List<UserDto> applicants = responseService.getApplicantsByVacancyId(vacancy.getId());
            if (!applicants.isEmpty()) {

                List<Map<String, Object>> applicantWithResponseIds = new ArrayList<>();

                for (UserDto applicant : applicants) {
                    Map<String, Object> applicantData = new HashMap<>();
                    applicantData.put("info", applicant);

                    List<RespondedApplicant> responses = responseRepository.findByVacancyId(vacancy.getId());
                    Long responseId = responses.stream()
                            .filter(r -> r.getResume().getApplicant().getId().equals(applicant.getId()))
                            .map(RespondedApplicant::getId)
                            .findFirst()
                            .orElse(null);

                    applicantData.put("responseId", responseId);
                    applicantWithResponseIds.add(applicantData);
                }

                Map<String, Object> item = new HashMap<>();
                item.put("vacancy", vacancy);
                item.put("applicantsData", applicantWithResponseIds);
                vacancyApplicantsList.add(item);
            }
        }

        model.addAttribute("vacancyApplicantsList", vacancyApplicantsList);
        return "company_responses";
    }

    @GetMapping("/{responseId}/chat")
    public String showChat(@PathVariable Long responseId, Model model, Principal principal) {
        if (principal == null) return "redirect:/auth/login";

        UserDto currentUser = userService.getByEmail(principal.getName());
        model.addAttribute("user", currentUser);

        RespondedApplicant response = responseRepository.findById(responseId)
                .orElseThrow(() -> new IllegalArgumentException("Отклик не найден"));

        model.addAttribute("response", response);
        model.addAttribute("chatMessages", response.getMessages());

        return "chat_page";
    }

    @PostMapping("/{responseId}/chat/send")
    public String sendMessage(@PathVariable Long responseId, @RequestParam String text, Principal principal) {
        if (principal == null || text.trim().isEmpty()) return "redirect:/auth/login";

        RespondedApplicant response = responseRepository.findById(responseId)
                .orElseThrow(() -> new IllegalArgumentException("Отклик не найден"));
        User currentUser = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));

        Message message = new Message();
        message.setRespondedApplicant(response);
        message.setSender(currentUser);
        message.setContent(text);

        messageRepository.save(message);

        return "redirect:/responses/" + responseId + "/chat";
    }
}