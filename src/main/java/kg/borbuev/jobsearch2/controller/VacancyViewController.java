package kg.borbuev.jobsearch2.controller;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vacancies")
@RequiredArgsConstructor
public class VacancyViewController {

    private final VacancyService vacancyService;
    private final UserService userService;

    @GetMapping("/create")
    public String showCreateForm(Model model, Authentication authentication) {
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
            @RequestParam(value = "sortBy", defaultValue = "publishedDate") String sortBy) {

        Page<VacancyDto> vacancyPage =
                vacancyService.getActiveVacancies(page, size, sortBy);

        model.addAttribute("vacancies", vacancyPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", vacancyPage.getTotalPages());
        model.addAttribute("sortBy", sortBy);

        return "vacancies_list";
    }

    @GetMapping("/{id}")
    public String showVacancyDetails(@PathVariable Long id, Model model) {
        VacancyDto vacancyDto = vacancyService.getById(id);

        model.addAttribute("vacancy", vacancyDto);
        return "vacancy_details";
    }
}