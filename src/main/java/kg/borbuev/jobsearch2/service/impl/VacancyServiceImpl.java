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
        vacancy.setExpFrom(null);
        vacancy.setExpTo(null);
        vacancy.setIsActive(true);

        vacancyDao.save(vacancy);

        return mapToDto(vacancy);
    }

    @Override
    public VacancyDto editVacancy(Long id, VacancyDto vacancyDto) {
        Vacancy vacancy = vacancyDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Вакансия с id " + id + " не найдена"));

        vacancy.setName(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCity(vacancyDto.getCity());
        vacancy.setSalaryFrom(vacancyDto.getSalaryFrom());
        vacancy.setSalaryTo(vacancyDto.getSalaryTo());

        vacancyDao.update(vacancy);

        return mapToDto(vacancy);
    }

    @Override
    public void deleteVacancy(Long id) {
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
                .experience(formatExperience(vacancy.getExpFrom(), vacancy.getExpTo()))
                .build();
    }

    public String formatExperience(Integer from, Integer to) {
        if (from == null && to == null) {
            return "Без опыта работы";
        }
        if (from != null && from == 0 && to == null) {
            return "Без опыта работы";
        }
        if (from != null && to != null) {
            return "Опыт работы от " + from + " до " + to + " лет";
        }
        if (from != null) {
            return "Опыт работы от " + from + " лет";
        }
        return "Опыт работы до " + to + " лет";
    }
}