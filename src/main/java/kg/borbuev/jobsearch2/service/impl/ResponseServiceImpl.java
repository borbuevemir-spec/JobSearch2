package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dto.ResponseDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.exception.ResourceNotFoundException;
import kg.borbuev.jobsearch2.model.RespondedApplicant;
import kg.borbuev.jobsearch2.model.Resume;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.model.Vacancy;
import kg.borbuev.jobsearch2.repository.ResponseRepository;
import kg.borbuev.jobsearch2.repository.ResumeRepository;
import kg.borbuev.jobsearch2.repository.VacancyRepository;
import kg.borbuev.jobsearch2.service.ResponseService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResponseServiceImpl implements ResponseService {

    private final VacancyRepository vacancyRepository;
    private final ResponseRepository responseRepository;
    private final ResumeRepository resumeRepository;
    private final VacancyService vacancyService;

    @Override
    public List<VacancyDto> getRespondedByUserId(Long userId) {
        return vacancyRepository.findRespondedByUserId(userId, Pageable.unpaged()).stream()
                .map(e -> VacancyDto.builder()
                        .id(e.getId())
                        .title(e.getTitle())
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
        List<RespondedApplicant> responses = responseRepository.findByVacancyId(vacancyId);

        return responses.stream()
                .map(response -> {
                    User applicant = response.getResume().getApplicant();

                    return UserDto.builder()
                            .id(applicant.getId())
                            .name(applicant.getName())
                            .surname(applicant.getSurname())
                            .age(applicant.getAge())
                            .email(applicant.getEmail())
                            .phone(applicant.getPhoneNumber())
                            .accountType(applicant.getAccountType())
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    public ResponseDto respondToVacancy(ResponseDto responseDto) {
        RespondedApplicant respondedApplicant = new RespondedApplicant();

        Resume resume = resumeRepository.findById(responseDto.getResumeId())
                .orElseThrow(ResourceNotFoundException::new);
        Vacancy vacancy = vacancyRepository.findById(responseDto.getVacancyId())
                .orElseThrow(ResourceNotFoundException::new);

        respondedApplicant.setResume(resume);
        respondedApplicant.setVacancy(vacancy);
        respondedApplicant.setConfirmation(false);

        responseRepository.save(respondedApplicant);

        return ResponseDto.builder()
                .id(respondedApplicant.getId())
                .resumeId(resume.getId())
                .vacancyId(vacancy.getId())
                .confirmation(respondedApplicant.getConfirmation())
                .build();
    }

    @Override
    public ResponseDto getById(Long id) {
        RespondedApplicant response = responseRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        return mapToDto(response);
    }

    @Override
    public List<ResponseDto> getByVacancyId(Long vacancyId) {
        Vacancy vacancy = vacancyRepository.getReferenceById(vacancyId);
        return responseRepository.findByVacancy(vacancy).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void deleteResponse(Long id) {
        responseRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        responseRepository.deleteById(id);
    }

    private ResponseDto mapToDto(RespondedApplicant respondedApplicant) {
        return ResponseDto.builder()
                .id(respondedApplicant.getId())
                .resumeId(respondedApplicant.getResume() != null ? respondedApplicant.getResume().getId() : null)
                .vacancyId(respondedApplicant.getVacancy() != null ? respondedApplicant.getVacancy().getId() : null)
                .build();
    }
}