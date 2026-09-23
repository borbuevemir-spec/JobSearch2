package kg.borbuev.jobsearch2.controller;

import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CompanyViewController {

    private final UserService userService;
    private final VacancyService vacancyService; // ДОБАВЛЕНО

    @GetMapping("/companies/list")
    public String showCompaniesList(
            Model model,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Page<UserDto> companiesPage = userService.getCompaniesList(page, size);

        model.addAttribute("companies", companiesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", companiesPage.getTotalPages());

        return "companies_list";
    }

    @GetMapping("/companies/{id}")
    public String showCompanyDetails(@PathVariable Long id, Model model) {
        UserDto companyDto = userService.getById(id);
        Page<VacancyDto> companyVacanciesPage = vacancyService.getByAuthorId(id, 0, 100);

        List<VacancyDto> activeVacancies = companyVacanciesPage.getContent().stream()
                .filter(v -> v.getIsActive() != null && v.getIsActive())
                .toList();

        model.addAttribute("company", companyDto);
        model.addAttribute("vacancies", activeVacancies);

        return "company_details";
    }

    @ModelAttribute("user")
    public UserDto addCurrentUserToModel(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getName())) {
            return userService.getByEmail(authentication.getName());
        }
        return null;
    }
}