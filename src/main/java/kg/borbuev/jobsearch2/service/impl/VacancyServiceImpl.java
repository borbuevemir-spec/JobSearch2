package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dao.UserDao;
import kg.borbuev.jobsearch2.dao.VacancyDao;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.exception.BusinessValidationException;
import kg.borbuev.jobsearch2.exception.ResourceNotFoundException;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.model.Vacancy;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyDao vacancyDao;
    private final UserDao userDao;

    @Override
    public List<VacancyDto> getVacanciesList() {
        return vacancyDao.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<VacancyDto> getActiveVacancies() {
        return vacancyDao.findActive().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<VacancyDto> getByCategory(Long categoryId) {
        return vacancyDao.findByCategory(categoryId).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<VacancyDto> getByAuthorId(Long authorId) {
        List<Vacancy> vacancies = vacancyDao.findByAuthorId(authorId);
        return vacancies.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public VacancyDto getById(Long id) {
        Vacancy vacancy = vacancyDao.findById(id).orElseThrow(ResourceNotFoundException::new);
        return mapToDto(vacancy);
    }

    @Override
    public VacancyDto createVacancy(Long categoryId, Long authorId, VacancyDto vacancyDto) {

        validateAuthorRole(authorId);
        validateVacancyRanges(vacancyDto);

        Vacancy vacancy = new Vacancy();

        vacancy.setCategoryId(categoryId);
        vacancy.setAuthorId(authorId);
        vacancy.setTitle(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCity(vacancyDto.getCity());
        vacancy.setSalaryFrom(vacancyDto.getSalaryFrom());
        vacancy.setSalaryTo(vacancyDto.getSalaryTo());
        vacancy.setExpFrom(vacancyDto.getExpFrom());
        vacancy.setExpTo(vacancyDto.getExpTo());
        vacancy.setIsActive(true);

        vacancyDao.save(vacancy);

        return mapToDto(vacancy);
    }

    @Override
    public VacancyDto editVacancy(Long id, VacancyDto vacancyDto) {

        Vacancy vacancy = vacancyDao.findById(id).orElseThrow(ResourceNotFoundException::new);

        validateVacancyRanges(vacancyDto);

        vacancy.setTitle(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCity(vacancyDto.getCity());
        vacancy.setSalaryFrom(vacancyDto.getSalaryFrom());
        vacancy.setSalaryTo(vacancyDto.getSalaryTo());
        vacancy.setExpFrom(vacancyDto.getExpFrom());
        vacancy.setExpTo(vacancyDto.getExpTo());
        vacancy.setUpdatedTime(LocalDateTime.now());

        vacancyDao.update(vacancy);

        return mapToDto(vacancy);
    }

    @Override
    public void deleteVacancy(Long id) {
        vacancyDao.findById(id).orElseThrow(ResourceNotFoundException::new);
        vacancyDao.deleteById(id);
    }

    private VacancyDto mapToDto(Vacancy vacancy) {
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
                .createdTime(vacancy.getUpdatedTime() != null ? vacancy.getUpdatedTime().toString() : "—")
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

    private void validateAuthorRole(Long authorId) {
        User author = userDao.findById(authorId)
                .orElseThrow(UserNotFoundException::new);

        if (author.getAccountType() != AccountType.EMPLOYER) {
            throw new BusinessValidationException
                    ("authorId", "Only users with EMPLOYER account type can create vacancies");
        }
    }

    private void validateVacancyRanges(VacancyDto dto) {
        if (dto.getSalaryTo() != null && dto.getSalaryFrom() != null
                && dto.getSalaryTo() < dto.getSalaryFrom()) {
            throw new BusinessValidationException
                    ("salaryTo", "Salary to must be greater than or equal to salary from");
        }

        if (dto.getExpTo() != null && dto.getExpFrom() != null
                && dto.getExpTo() < dto.getExpFrom()) {
            throw new BusinessValidationException
                    ("expTo", "Experience to must be greater than or equal to experience from");
        }
    }
}