package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.exception.BusinessValidationException;
import kg.borbuev.jobsearch2.exception.ResourceNotFoundException;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.Category;
import kg.borbuev.jobsearch2.model.Resume;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.repository.CategoryRepository;
import kg.borbuev.jobsearch2.repository.ResumeRepository;
import kg.borbuev.jobsearch2.repository.UserRepository;
import kg.borbuev.jobsearch2.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<ResumeDto> getResumesList() {
        return resumeRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public ResumeDto getById(Long id) {
        Resume resume = resumeRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        return mapToDto(resume);
    }

    @Override
    public List<ResumeDto> getByCategory(Long categoryId) {
        Category category = categoryRepository.getReferenceById(categoryId);
        return resumeRepository.findByCategory(category).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<ResumeDto> getByApplicant(Long applicantId) {
        User applicant = userRepository.getReferenceById(applicantId);
        return resumeRepository.findByApplicant(applicant).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public ResumeDto createResume(Long categoryId, Long applicantId, ResumeDto resumeDto) {
        User applicant = validateApplicantRole(applicantId);
        validateResumeRanges(resumeDto);

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(ResourceNotFoundException::new);

        Resume resume = new Resume();

        resume.setCategory(category);
        resume.setApplicant(applicant);

        resume.setTitle(resumeDto.getTitle());
        resume.setDescription(resumeDto.getDescription());
        resume.setCity(resumeDto.getCity());
        resume.setSalaryFrom(resumeDto.getSalaryFrom());
        resume.setSalaryTo(resumeDto.getSalaryTo());
        resume.setIsActive(true);
        resume.setCreatedDate(LocalDateTime.now());
        resume.setUpdatedTime(LocalDateTime.now());

        if (resumeDto.getExperiences() != null) {
            resumeDto.getExperiences().forEach(exp -> exp.setResume(resume));
            resume.setExperiences(resumeDto.getExperiences());
        }

        if (resumeDto.getEducations() != null) {
            resumeDto.getEducations().forEach(edu -> edu.setResume(resume));
            resume.setEducations(resumeDto.getEducations());
        }

        if (resumeDto.getContacts() != null) {
            resumeDto.getContacts().forEach(contact -> contact.setResume(resume));
            resume.setContacts(resumeDto.getContacts());
        }

        resumeRepository.save(resume);
        return mapToDto(resume);
    }

    @Override
    public ResumeDto editResume(Long id, ResumeDto resumeDto) {
        Resume resume = resumeRepository.findById(id).orElseThrow(ResourceNotFoundException::new);

        validateResumeRanges(resumeDto);

        resume.setTitle(resumeDto.getTitle());
        resume.setDescription(resumeDto.getDescription());
        resume.setCity(resumeDto.getCity());
        resume.setSalaryFrom(resumeDto.getSalaryFrom());
        resume.setSalaryTo(resumeDto.getSalaryTo());
        resume.setExperiences(resumeDto.getExperiences());
        resume.setEducations(resumeDto.getEducations());
        resume.setUpdatedTime(LocalDateTime.now());

        resumeRepository.save(resume);
        return mapToDto(resume);
    }

    @Override
    public void deleteResume(Long id) {
        resumeRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        resumeRepository.deleteById(id);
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
                .contacts(resume.getContacts() != null ? resume.getContacts() : List.of())
                .updatedTime(resume.getUpdatedTime())
                .build();
    }

    private User validateApplicantRole(Long applicantId) {
        User applicant = userRepository.findById(applicantId)
                .orElseThrow(UserNotFoundException::new);

        if (applicant.getAccountType() != AccountType.APPLICANT) {
            throw new BusinessValidationException
                    ("applicantId", "Only users with APPLICANT account type can create resumes");
        }

        return applicant;
    }

    private void validateResumeRanges(ResumeDto dto) {
        if (dto.getSalaryTo() != null && dto.getSalaryFrom() != null
                && dto.getSalaryTo() < dto.getSalaryFrom()) {
            throw new BusinessValidationException
                    ("salaryTo", "Salary to must be greater than or equal to salary from");
        }
    }
}