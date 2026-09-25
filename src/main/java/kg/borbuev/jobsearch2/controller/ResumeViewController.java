package kg.borbuev.jobsearch2.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.repository.CategoryRepository;
import kg.borbuev.jobsearch2.service.ResumeService;
import kg.borbuev.jobsearch2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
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
    private final CategoryRepository categoryRepository;

    @GetMapping("/create")
    public String showCreateForm(Model model, HttpServletRequest request) {
        model.addAttribute("resumeDto", new ResumeDto());

        CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
        if (csrfToken != null) {
            model.addAttribute("_csrf", csrfToken);
        }

        return "resume_create";
    }

    @PostMapping("/create")
    public String handleCreateResume(@Valid @ModelAttribute("resumeDto") ResumeDto resumeDto,
                                     BindingResult bindingResult,
                                     Authentication authentication,
                                     Model model,
                                     HttpServletRequest request) {

        if (bindingResult.hasErrors()) {
            CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
            if (csrfToken != null) {
                model.addAttribute("_csrf", csrfToken);
            }
            return "resume_create";
        }

        String currentEmail = authentication.getName();
        UserDto currentUser = userService.getByEmail(currentEmail);

        resumeService.createResume(resumeDto.getCategoryId(), currentUser.getId(), resumeDto);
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
    public String showResumesList(
            Model model,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sortOrder", defaultValue = "updatedTime_desc") String sortOrder,
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "categoryId", required = false) Long categoryId) {

        String sortBy = "updatedTime";
        String direction = "desc";

        if (sortOrder != null && sortOrder.contains("_")) {
            String[] parts = sortOrder.split("_");
            sortBy = parts[0];
            direction = parts[1];
        }

        Page<ResumeDto> resumePage =
                resumeService.getResumesList(page, size, sortBy, direction, search, categoryId);

        model.addAttribute("resumes", resumePage.getContent());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", resumePage.getTotalPages());
        model.addAttribute("sortOrder", sortOrder);
        model.addAttribute("search", search);
        model.addAttribute("selectedCategoryId", categoryId);

        return "resumes_list";
    }

    @ModelAttribute("user")
    public UserDto addCurrentUserToModel(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()
                && !authentication.getName().equals("anonymousUser")) {
            return userService.getByEmail(authentication.getName());
        }
        return null;
    }

    @PostMapping("/{id}/toggle-status")
    public String toggleResumeStatus(@PathVariable Long id) {
        resumeService.toggleResumeStatus(id);
        return "redirect:/profile";
    }
}