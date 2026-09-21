package kg.borbuev.jobsearch2.controller;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.service.ResumeService;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProfileViewController {

    private final UserService userService;
    private final ResumeService resumeService;
    private final VacancyService vacancyService;

    @GetMapping("/profile")
    public String showProfilePage(Model model, Authentication authentication) {
        String currentEmail = authentication.getName();
        UserDto user = userService.getByEmail(currentEmail);

        List<ResumeDto> userResumes = resumeService.getByApplicant(user.getId());
        List<VacancyDto> userVacancies = vacancyService.getByAuthorId(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("resumes", userResumes);
        model.addAttribute("vacancies", userVacancies);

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