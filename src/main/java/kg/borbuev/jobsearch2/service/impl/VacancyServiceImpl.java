package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.exception.BusinessValidationException;
import kg.borbuev.jobsearch2.exception.ResourceNotFoundException;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.Category;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.model.Vacancy;
import kg.borbuev.jobsearch2.repository.CategoryRepository;
import kg.borbuev.jobsearch2.repository.UserRepository;
import kg.borbuev.jobsearch2.repository.VacancyRepository;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyRepository vacancyRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<VacancyDto> getVacanciesList() {
        return vacancyRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<VacancyDto> getByCategory(Long categoryId) {
        Category category = categoryRepository.getReferenceById(categoryId);
        return vacancyRepository.findByCategory(category, Pageable.unpaged()).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public VacancyDto getById(Long id) {
        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        return mapToDto(vacancy);
    }

    @Override
    public VacancyDto createVacancy(Long categoryId, Long authorId, VacancyDto vacancyDto) {

        validateAuthorRole(authorId);
        validateVacancyRanges(vacancyDto);

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(ResourceNotFoundException::new);

        User author = userRepository.findById(authorId)
                .orElseThrow(UserNotFoundException::new);

        Vacancy vacancy = getVacancy(vacancyDto, category, author);

        vacancyRepository.save(vacancy);
        return mapToDto(vacancy);
    }

    @Override
    public void toggleVacancyStatus(Long id) {
        Vacancy vacancy = vacancyRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);

        vacancy.setIsActive(!vacancy.getIsActive());
        vacancy.setUpdatedTime(LocalDateTime.now());
        vacancyRepository.save(vacancy);
    }

    private static @NonNull Vacancy getVacancy(VacancyDto vacancyDto, Category category, User author) {
        Vacancy vacancy = new Vacancy();

        vacancy.setCategory(category);
        vacancy.setAuthor(author);
        vacancy.setTitle(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCity(vacancyDto.getCity());
        vacancy.setSalaryFrom(vacancyDto.getSalaryFrom());
        vacancy.setSalaryTo(vacancyDto.getSalaryTo());
        vacancy.setExpFrom(vacancyDto.getExpFrom());
        vacancy.setExpTo(vacancyDto.getExpTo());
        vacancy.setIsActive(true);
        return vacancy;
    }

    @Override
    public VacancyDto editVacancy(Long id, VacancyDto vacancyDto) {

        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow(ResourceNotFoundException::new);

        validateVacancyRanges(vacancyDto);

        vacancy.setTitle(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCity(vacancyDto.getCity());
        vacancy.setSalaryFrom(vacancyDto.getSalaryFrom());
        vacancy.setSalaryTo(vacancyDto.getSalaryTo());
        vacancy.setExpFrom(vacancyDto.getExpFrom());
        vacancy.setExpTo(vacancyDto.getExpTo());
        vacancy.setUpdatedTime(LocalDateTime.now());

        vacancyRepository.save(vacancy);

        return mapToDto(vacancy);
    }

    @Override
    public void deleteVacancy(Long id) {
        vacancyRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        vacancyRepository.deleteById(id);
    }

    private VacancyDto mapToDto(Vacancy vacancy) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

        String formattedDate = vacancy.getUpdatedTime() != null
                ? vacancy.getUpdatedTime().format(formatter)
                : "—";

        return VacancyDto.builder()
                .id(vacancy.getId())
                .title(vacancy.getTitle())
                .description(vacancy.getDescription())
                .city(vacancy.getCity())
                .salaryFrom(vacancy.getSalaryFrom())
                .salaryTo(vacancy.getSalaryTo())
                .expFrom(vacancy.getExpFrom())
                .expTo(vacancy.getExpTo())
                .isActive(vacancy.getIsActive())
                .experience(formatExperience(vacancy.getExpFrom(), vacancy.getExpTo()))
                .updatedTime(vacancy.getUpdatedTime())
                .updatedTimeFormatted(formattedDate)
                .categoryId(vacancy.getCategory() != null ? vacancy.getCategory().getId() : null)
                .authorId(vacancy.getAuthor() != null ? vacancy.getAuthor().getId() : null)
                .build();
    }

    @Override
    public String formatExperience(Integer from, Integer to) {
        if (from == null && to == null) {
            return "Without work experience";
        }
        if (from != null && from == 0 && to == null) {
            return "Without work experience";
        }
        if (from != null && to != null) {
            return "Work experience from " + from + " to " + to + " years";
        }
        if (from != null) {
            return "Work experience from " + from + " years";
        }
        return "Work experience to " + to + " years";
    }

    @Override
    public Page<VacancyDto> getActiveVacancies(int page, int size, String sortBy, String direction, String search, Long categoryId) {
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = "responses".equals(sortBy)
                ? PageRequest.of(page, size)
                : PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

        if ("responses".equals(sortBy)) {
            return vacancyRepository.findByIsActiveTrueOrderByResponsesCountDesc(pageable).map(this::mapToDto);
        }

        String searchKeyword = (search != null) ? search.trim() : "";

        if (!searchKeyword.isEmpty()) {
            if (categoryId != null) {
                return vacancyRepository.searchByCategory(searchKeyword, categoryId, pageable).map(this::mapToDto);
            } else {
                return vacancyRepository.searchGlobal(searchKeyword, pageable).map(this::mapToDto);
            }
        }

        if (categoryId != null) {
            Category category = new Category();
            category.setId(categoryId);
            return vacancyRepository.findByCategory(category, pageable).map(this::mapToDto);
        }

        return vacancyRepository.findByIsActiveTrue(pageable).map(this::mapToDto);
    }

    @Override
    public Page<VacancyDto> getByAuthorId(Long authorId, int page, int size) {
        User author = userRepository.getReferenceById(authorId);

        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedTime").descending());

        return vacancyRepository.findByAuthor(author, pageable).map(this::mapToDto);
    }

    private void validateAuthorRole(Long authorId) {
        User author = userRepository.findById(authorId)
                .orElseThrow(UserNotFoundException::new);

        if (author.getAccountType() != AccountType.EMPLOYER) {
            throw new BusinessValidationException
                    ("vacancy.author.role.invalid", "authorId");
        }
    }

    private void validateVacancyRanges(VacancyDto dto) {
        if (dto.getSalaryTo() != null && dto.getSalaryFrom() != null
                && dto.getSalaryTo() < dto.getSalaryFrom()) {
            throw new BusinessValidationException
                    ("vacancy.salary.range.invalid", "salaryTo");
        }

        if (dto.getExpTo() != null && dto.getExpFrom() != null
                && dto.getExpTo() < dto.getExpFrom()) {
            throw new BusinessValidationException
                    ("vacancy.experience.range.invalid", "expTo");
        }
    }
}