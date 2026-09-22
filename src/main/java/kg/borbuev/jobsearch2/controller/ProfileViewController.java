package kg.borbuev.jobsearch2.controller;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.enums.AccountType;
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

import java.util.Collections;

@Controller
@RequiredArgsConstructor
public class ProfileViewController {

    private final UserService userService;
    private final ResumeService resumeService;
    private final VacancyService vacancyService;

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
    public String handleEditProfile(@Valid @ModelAttribute UserDto userDto,
                                    BindingResult bindingResult,
                                    Authentication authentication) {
        if (bindingResult.hasFieldErrors("password")) {
            bindingResult.getFieldValue("password");
        }

        if (bindingResult.getFieldErrors().stream().
                anyMatch(e -> !e.getField().equals("password"))) {
            return "profile_edit";
        }

        String currentEmail = authentication.getName();
        UserDto currentUser = userService.getByEmail(currentEmail);
        userDto.setId(currentUser.getId());
        userDto.setEmail(currentUser.getEmail());
        userDto.setPassword(currentUser.getPassword());

        userService.editUser(currentUser.getId(), userDto);
        return "redirect:/profile";
    }
}