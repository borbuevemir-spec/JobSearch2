package kg.borbuev.jobsearch2.service;

import kg.borbuev.jobsearch2.dto.VacancyDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface VacancyService {

    VacancyDto createVacancy(Long categoryId, Long authorId, VacancyDto vacancyDto);

    VacancyDto editVacancy(Long id, VacancyDto vacancyDto);

    void deleteVacancy(Long id);

    List<VacancyDto> getVacanciesList();

    VacancyDto getById(Long id);

    List<VacancyDto> getByCategory(Long categoryId);

    String formatExperience(Integer from, Integer to);

    Page<VacancyDto> getActiveVacancies(int page, int size, String sortBy, String direction, String search, Long categoryId);

    Page<VacancyDto> getByAuthorId(Long authorId, int page, int size);

    void toggleVacancyStatus(Long id);

}