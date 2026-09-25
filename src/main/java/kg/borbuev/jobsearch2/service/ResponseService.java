package kg.borbuev.jobsearch2.service;

import kg.borbuev.jobsearch2.dto.ResponseDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;

import java.util.List;

public interface ResponseService {

    List<VacancyDto> getRespondedByUserId(Long userId);

    List<UserDto> getApplicantsByVacancyId(Long vacancyId);

    ResponseDto respondToVacancy(ResponseDto responseDto);

    ResponseDto getById(Long id);

    List<ResponseDto> getByVacancyId(Long vacancyId);

    void deleteResponse(Long id);

}