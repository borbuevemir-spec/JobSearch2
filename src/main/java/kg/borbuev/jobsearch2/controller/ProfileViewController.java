package kg.borbuev.jobsearch2.controller;

import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.model.RespondedApplicant;
import kg.borbuev.jobsearch2.repository.ResponseRepository;
import kg.borbuev.jobsearch2.service.ResponseService;
import kg.borbuev.jobsearch2.service.ResumeService;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.security.Principal;
import java.util.*;

@Controller
@RequiredArgsConstructor
public class ProfileViewController {

    private final UserService userService;
    private final ResumeService resumeService;
    private final VacancyService vacancyService;
    private final ResponseService responseService;
    private final ResponseRepository responseRepository;

    @GetMapping("/profile")
    public String showProfilePage(
            Model model,
            Authentication authentication,
            @RequestParam(value = "vacancyPage", defaultValue = "0") int vacancyPage,
            @RequestParam(value = "vacancySize", defaultValue = "3") int vacancySize,
            @RequestParam(value = "resumePage", defaultValue = "0") int resumePage,
            @RequestParam(value = "resumeSize", defaultValue = "3") int resumeSize) {

        String currentEmail = authentication.getName();
        UserDto user = userService.getByEmail(currentEmail);
        model.addAttribute("user", user);

        if (user.getAccountType() == AccountType.EMPLOYER) {
            Page<VacancyDto> userVacanciesPage =
                    vacancyService.getByAuthorId(user.getId(), vacancyPage, vacancySize);

            model.addAttribute("vacancies", userVacanciesPage.getContent());
            model.addAttribute("currentVacancyPage", vacancyPage);
            model.addAttribute("totalVacancyPages", userVacanciesPage.getTotalPages());
            model.addAttribute("resumes", Collections.emptyList());
            model.addAttribute("currentResumePage", 0);
            model.addAttribute("totalResumePages", 0);
        } else {
            Page<ResumeDto> userResumesPage =
                    resumeService.getByApplicant(user.getId(), resumePage, resumeSize);

            model.addAttribute("resumes", userResumesPage.getContent());
            model.addAttribute("currentResumePage", resumePage);
            model.addAttribute("totalResumePages", userResumesPage.getTotalPages());
            model.addAttribute("vacancies", Collections.emptyList());
            model.addAttribute("currentVacancyPage", 0);
            model.addAttribute("totalVacancyPages", 0);
        }

        return "profile";
    }

    @GetMapping("/profile/edit")
    public String showEditPage(Model model, Authentication authentication) {

        String currentEmail = authentication.getName();
        UserDto user = userService.getByEmail(currentEmail);

        model.addAttribute("user", user);

        return "profile_edit";
    }

    @PostMapping("/profile/edit")
    public String handleEditProfile(@ModelAttribute("user") UserDto userDto,
                                    BindingResult bindingResult,
                                    @RequestParam("avatarFile") MultipartFile file,
                                    Authentication authentication,
                                    Model model) {

        String currentEmail = authentication.getName();
        UserDto currentUser = userService.getByEmail(currentEmail);

        userDto.setId(currentUser.getId());
        userDto.setEmail(currentUser.getEmail());
        userDto.setAccountType(currentUser.getAccountType());
        userDto.setPassword(currentUser.getPassword());

        if (currentUser.getAccountType() == AccountType.EMPLOYER) {
            userDto.setAge(currentUser.getAge() != null ? currentUser.getAge() : 18);
        }

        boolean hasFormErrors = bindingResult.getFieldErrors().stream()
                .anyMatch(e -> e.getField().equals("name")
                        || e.getField().equals("surname")
                        || e.getField().equals("phone"));

        if (hasFormErrors) {
            model.addAttribute("user", userDto);
            model.addAttribute("bindingResult", bindingResult);
            return "profile_edit";
        }

        if (file != null && !file.isEmpty()) {
            try {
                String uploadDir = System.getProperty("user.dir") + File.separator + "uploads" + File.separator;
                File dir = new File(uploadDir);
                if (!dir.exists() && !dir.mkdirs()) {
                    throw new IOException("Failed to create directory: " + dir.getAbsolutePath());
                }

                String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                File destinationFile = new File(uploadDir + uniqueFileName);
                file.transferTo(destinationFile);

                userDto.setAvatarUrl("/uploads/" + uniqueFileName);
            } catch (IOException e) {
                userDto.setAvatarUrl(currentUser.getAvatarUrl());
            }
        } else {
            userDto.setAvatarUrl(currentUser.getAvatarUrl());
        }

        userService.editUser(currentUser.getId(), userDto);
        return "redirect:/profile";
    }

    @GetMapping("/responses/applicant")
    public String showApplicantResponses(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/auth/login";
        }

        UserDto applicant = userService.getByEmail(principal.getName());
        model.addAttribute("user", applicant);

        List<VacancyDto> myVacancies = responseService.getRespondedByUserId(applicant.getId());
        List<Map<String, Object>> applicantVacanciesList = new ArrayList<>();

        for (VacancyDto vacancy : myVacancies) {
            Map<String, Object> item = new HashMap<>();
            item.put("vacancy", vacancy);

            List<RespondedApplicant> responses = responseRepository.findByVacancyId(vacancy.getId());
            Long responseId = responses.stream()
                    .filter(r -> r.getResume().getApplicant().getId().equals(applicant.getId()))
                    .map(RespondedApplicant::getId)
                    .findFirst()
                    .orElse(null);

            item.put("responseId", responseId);
            applicantVacanciesList.add(item);
        }

        model.addAttribute("applicantVacanciesList", applicantVacanciesList);
        return "applicant_responses";
    }
}