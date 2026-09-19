package kg.borbuev.jobsearch2.service;

import kg.borbuev.jobsearch2.dto.VacancyDto;

import java.util.List;

public interface VacancyService {

    VacancyDto createVacancy(Long categoryId, Long authorId, VacancyDto vacancyDto);

    VacancyDto editVacancy(Long id, VacancyDto vacancyDto);

    void deleteVacancy(Long id);

    List<VacancyDto> getVacanciesList();

    List<VacancyDto> getActiveVacancies();

    VacancyDto getById(Long id);

    List<VacancyDto> getByCategory(Long categoryId);

    List<VacancyDto> getByAuthorId(Long authorId);

    String formatExperience(Integer from, Integer to);
}