package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dao.ResumeDao;
import kg.borbuev.jobsearch2.dao.UserDao;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.exception.BusinessValidationException;
import kg.borbuev.jobsearch2.exception.ResourceNotFoundException;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.Resume;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeDao resumeDao;
    private final UserDao userDao;

    @Override
    public List<ResumeDto> getResumesList() {
        return resumeDao.findAll().stream()
                .map(resume -> resumeDao.findById(resume.getId()).orElse(resume))
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public ResumeDto getById(Long id) {
        Resume resume = resumeDao.findById(id).orElseThrow(ResourceNotFoundException::new);
        return mapToDto(resume);
    }

    @Override
    public List<ResumeDto> getByCategory(Long categoryId) {
        return resumeDao.findByCategory(categoryId).stream()
                .map(resume -> resumeDao.findById(resume.getId()).orElse(resume))
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<ResumeDto> getByApplicant(Long applicantId) {
        return resumeDao.findByApplicant(applicantId).stream()
                .map(resume -> resumeDao.findById(resume.getId()).orElse(resume))
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public ResumeDto createResume(Long categoryId, Long applicantId, ResumeDto resumeDto) {
        validateApplicantRole(applicantId);
        validateResumeRanges(resumeDto);

        Resume resume = new Resume();
        resume.setCategoryId(categoryId);
        resume.setApplicantId(applicantId);
        resume.setTitle(resumeDto.getTitle());
        resume.setDescription(resumeDto.getDescription());
        resume.setCity(resumeDto.getCity());
        resume.setSalaryFrom(resumeDto.getSalaryFrom());
        resume.setSalaryTo(resumeDto.getSalaryTo());
        resume.setExperiences(resumeDto.getExperiences());
        resume.setEducations(resumeDto.getEducations());

        resumeDao.save(resume);
        return mapToDto(resume);
    }

    @Override
    public ResumeDto editResume(Long id, ResumeDto resumeDto) {
        Resume resume = resumeDao.findById(id).orElseThrow(ResourceNotFoundException::new);

        validateResumeRanges(resumeDto);

        resume.setTitle(resumeDto.getTitle());
        resume.setDescription(resumeDto.getDescription());
        resume.setCity(resumeDto.getCity());
        resume.setSalaryFrom(resumeDto.getSalaryFrom());
        resume.setSalaryTo(resumeDto.getSalaryTo());
        resume.setExperiences(resumeDto.getExperiences());
        resume.setEducations(resumeDto.getEducations());

        resumeDao.update(resume);
        return mapToDto(resume);
    }

    @Override
    public void deleteResume(Long id) {
        resumeDao.findById(id).orElseThrow(ResourceNotFoundException::new);
        resumeDao.deleteById(id);
    }

    private ResumeDto mapToDto(Resume resume) {
        return ResumeDto.builder()
                .id(resume.getId())
                .title(resume.getTitle())
                .description(resume.getDescription())
                .city(resume.getCity())
                .salaryFrom(resume.getSalaryFrom())
                .salaryTo(resume.getSalaryTo())
                .isActive(resume.getIsActive())
                .experiences(resume.getExperiences())
                .educations(resume.getEducations())
                .contacts(resume.getContacts())
                .updatedTime(resume.getUpdatedTime())
                .build();
    }

    private void validateApplicantRole(Long applicantId) {
        User applicant = userDao.findById(applicantId)
                .orElseThrow(UserNotFoundException::new);

        if (applicant.getAccountType() != AccountType.APPLICANT) {
            throw new BusinessValidationException
                    ("applicantId", "Only users with APPLICANT account type can create resumes");
        }
    }

    private void validateResumeRanges(ResumeDto dto) {
        if (dto.getSalaryTo() != null && dto.getSalaryFrom() != null
                && dto.getSalaryTo() < dto.getSalaryFrom()) {
            throw new BusinessValidationException
                    ("salaryTo", "Salary to must be greater than or equal to salary from");
        }
    }
}