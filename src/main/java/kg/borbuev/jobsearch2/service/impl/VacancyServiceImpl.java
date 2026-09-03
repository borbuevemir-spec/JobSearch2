package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dao.VacancyDao;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.model.Vacancy;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyDao vacancyDao;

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
    public VacancyDto getById(Long id) {
        Vacancy vacancy = vacancyDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found with id: " + id));

        return mapToDto(vacancy);
    }

    @Override
    public VacancyDto createVacancy(Long categoryId, Long authorId, VacancyDto vacancyDto) {
        Vacancy vacancy = new Vacancy();

        vacancy.setCategoryId(categoryId);
        vacancy.setAuthorId(authorId);
        vacancy.setName(vacancyDto.getTitle());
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
        Vacancy vacancy = vacancyDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found with id: " + id));

        vacancy.setName(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCity(vacancyDto.getCity());
        vacancy.setSalaryFrom(vacancyDto.getSalaryFrom());
        vacancy.setSalaryTo(vacancyDto.getSalaryTo());
        vacancy.setExpFrom(vacancyDto.getExpFrom());
        vacancy.setExpTo(vacancyDto.getExpTo());

        vacancyDao.update(vacancy);

        return mapToDto(vacancy);
    }

    @Override
    public void deleteVacancy(Long id) {
        vacancyDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found with id: " + id));

        vacancyDao.deleteById(id);
    }

    private VacancyDto mapToDto(Vacancy vacancy) {
        return VacancyDto.builder()
                .id(vacancy.getId())
                .title(vacancy.getName())
                .description(vacancy.getDescription())
                .city(vacancy.getCity())
                .salaryFrom(vacancy.getSalaryFrom())
                .salaryTo(vacancy.getSalaryTo())
                .expFrom(vacancy.getExpFrom())
                .expTo(vacancy.getExpTo())
                .isActive(vacancy.getIsActive())
                .experience(formatExperience(vacancy.getExpFrom(), vacancy.getExpTo()))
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
}