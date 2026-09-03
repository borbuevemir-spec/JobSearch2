package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dao.ResponseDao;
import kg.borbuev.jobsearch2.dao.UserDao;
import kg.borbuev.jobsearch2.dao.VacancyDao;
import kg.borbuev.jobsearch2.dto.ResponseDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.model.RespondedApplicant;
import kg.borbuev.jobsearch2.service.ResponseService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ResponseServiceImpl implements ResponseService {

    private final VacancyDao vacancyDao;
    private final UserDao userDao;
    private final ResponseDao responseDao;
    private final VacancyService vacancyService;

    @Override
    public List<VacancyDto> getRespondedByUserId(Long userId) {
        return vacancyDao.findRespondedByUserId(userId).stream()
                .map(e -> VacancyDto.builder()
                        .id(e.getId())
                        .title(e.getName())
                        .description(e.getDescription())
                        .city(e.getCity())
                        .salaryFrom(e.getSalaryFrom())
                        .salaryTo(e.getSalaryTo())
                        .experience(vacancyService.formatExperience(e.getExpFrom(), e.getExpTo()))
                        .build()
                )
                .toList();
    }

    @Override
    public List<UserDto> getApplicantsByVacancyId(Long vacancyId) {
        return userDao.findApplicantsByVacancyId(vacancyId).stream()
                .map(e -> UserDto.builder()
                        .id(e.getId())
                        .name(e.getName())
                        .surname(e.getSurname())
                        .email(e.getEmail())
                        .phone(e.getPhoneNumber())
                        .accountType(e.getAccountType())
                        .avatarUrl(e.getAvatar())
                        .build()
                )
                .toList();
    }

    @Override
    public ResponseDto respondToVacancy(ResponseDto responseDto) {
        RespondedApplicant respondedApplicant = new RespondedApplicant();

        respondedApplicant.setResumeId(responseDto.getResumeId());
        respondedApplicant.setVacancyId(responseDto.getVacancyId());
        respondedApplicant.setConfirmation(true);

        responseDao.save(respondedApplicant);

        return ResponseDto.builder()
                .id(respondedApplicant.getId())
                .resumeId(respondedApplicant.getResumeId())
                .vacancyId(respondedApplicant.getVacancyId())
                .build();
    }

    @Override
    public ResponseDto getById(Long id) {
        RespondedApplicant response = responseDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Отклик с id " + id + " не найден"));
        return mapToDto(response);
    }

    @Override
    public List<ResponseDto> getByVacancyId(Long vacancyId) {
        return responseDao.findByVacancyId(vacancyId).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void deleteResponse(Long id) {
        responseDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Отклик с id " + id + " не найден"));
        responseDao.deleteById(id);
    }

    private ResponseDto mapToDto(RespondedApplicant respondedApplicant) {
        return ResponseDto.builder()
                .id(respondedApplicant.getId())
                .resumeId(respondedApplicant.getResumeId())
                .vacancyId(respondedApplicant.getVacancyId())
                .build();
    }
}