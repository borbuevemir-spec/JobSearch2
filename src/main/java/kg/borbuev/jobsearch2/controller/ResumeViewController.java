package kg.borbuev.jobsearch2.controller;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.service.ResumeService;
import kg.borbuev.jobsearch2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/resumes")
@RequiredArgsConstructor
public class ResumeViewController {

    private final ResumeService resumeService;
    private final UserService userService;

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("resumeDto", new ResumeDto());
        return "resume_create";
    }

    @PostMapping("/create")
    public String handleCreateResume(@Valid @ModelAttribute("resumeDto") ResumeDto resumeDto,
                                     BindingResult bindingResult,
                                     @RequestParam("categoryId") Long categoryId,
                                     Authentication authentication) {
        if (bindingResult.hasErrors()) {
            return "resume_create";
        }

        String currentEmail = authentication.getName();
        UserDto currentUser = userService.getByEmail(currentEmail);

        resumeService.createResume(categoryId, currentUser.getId(), resumeDto);
        return "redirect:/profile";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        ResumeDto resumeDto = resumeService.getById(id);
        model.addAttribute("resumeDto", resumeDto);
        return "resume_edit";
    }

    @PostMapping("/{id}/edit")
    public String handleEditResume(@PathVariable Long id,
                                   @Valid @ModelAttribute("resumeDto") ResumeDto resumeDto,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "resume_edit";
        }

        resumeDto.setId(id);
        resumeService.editResume(id, resumeDto);
        return "redirect:/profile";
    }

    @PostMapping("/{id}/refresh")
    public String refreshResumeDate(@PathVariable Long id) {
        ResumeDto resumeDto = resumeService.getById(id);
        resumeService.editResume(id, resumeDto);
        return "redirect:/profile";
    }

    @GetMapping("/list")
    public String showResumesList(Model model) {
        model.addAttribute("resumes", resumeService.getResumesList());
        return "resumes_list";
    }
}