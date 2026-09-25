package kg.borbuev.jobsearch2.controller;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.repository.CategoryRepository;
import kg.borbuev.jobsearch2.service.ResumeService;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/vacancies")
@RequiredArgsConstructor
public class VacancyViewController {

    private final VacancyService vacancyService;
    private final UserService userService;
    private final ResumeService resumeService;
    private final CategoryRepository categoryRepository;

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("vacancyDto", new VacancyDto());
        return "vacancy_create";
    }

    @PostMapping("/create")
    public String handleCreateVacancy(@Valid @ModelAttribute("vacancyDto") VacancyDto vacancyDto,
                                      BindingResult bindingResult,
                                      @RequestParam("categoryId") Long categoryId,
                                      Authentication authentication) {
        if (bindingResult.hasErrors()) {
            return "vacancy_create";
        }

        String currentEmail = authentication.getName();
        UserDto currentUser = userService.getByEmail(currentEmail);

        vacancyService.createVacancy(categoryId, currentUser.getId(), vacancyDto);
        return "redirect:/profile";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        VacancyDto vacancyDto = vacancyService.getById(id);
        model.addAttribute("vacancyDto", vacancyDto);
        return "vacancy_edit";
    }

    @PostMapping("/{id}/edit")
    public String handleEditVacancy(@PathVariable Long id,
                                    @Valid @ModelAttribute("vacancyDto") VacancyDto vacancyDto,
                                    BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "vacancy_edit";
        }

        vacancyDto.setId(id);
        vacancyService.editVacancy(id, vacancyDto);
        return "redirect:/profile";
    }

    @PostMapping("/{id}/refresh")
    public String refreshVacancyDate(@PathVariable Long id) {
        VacancyDto vacancyDto = vacancyService.getById(id);

        vacancyService.editVacancy(id, vacancyDto);

        return "redirect:/profile";
    }

    @GetMapping("/list")
    public String showVacanciesList(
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
        } else if ("responses".equals(sortOrder)) {
            sortBy = "responses";
        }

        Page<VacancyDto> vacancyPage =
                vacancyService.getActiveVacancies(page, size, sortBy, direction, search, categoryId);

        model.addAttribute("vacancies", vacancyPage.getContent());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", vacancyPage.getTotalPages());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        model.addAttribute("sortOrder", sortOrder);
        model.addAttribute("search", search);
        model.addAttribute("selectedCategoryId", categoryId);

        return "vacancies_list";
    }

    @GetMapping("/{id}")
    public String showVacancyDetails(@PathVariable Long id, Model model, Principal principal) {
        VacancyDto vacancy = vacancyService.getById(id);
        model.addAttribute("vacancy", vacancy);

        if (principal != null) {
            UserDto user = userService.getByEmail(principal.getName());

            if (user != null && user.getAccountType() != null && "APPLICANT".equals(user.getAccountType().toString())) {
                List<ResumeDto> userResumes = resumeService.getActiveResumesByAuthorId(user.getId());
                model.addAttribute("userResumes", userResumes);
            }
        }

        return "vacancy_details";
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
    public String toggleVacancyStatus(@PathVariable Long id) {
        vacancyService.toggleVacancyStatus(id);
        return "redirect:/profile";
    }
}