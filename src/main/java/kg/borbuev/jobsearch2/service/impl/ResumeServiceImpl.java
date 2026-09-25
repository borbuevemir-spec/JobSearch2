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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public Page<ResumeDto> getResumesList(int page, int size, String sortBy, String direction, String search, Long categoryId) {
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

        String searchKeyword = (search != null) ? search.trim() : "";

        if (!searchKeyword.isEmpty()) {
            if (categoryId != null) {
                return resumeRepository.searchByCategory(searchKeyword, categoryId, pageable).map(this::mapToDto);
            } else {
                return resumeRepository.searchGlobal(searchKeyword, pageable).map(this::mapToDto);
            }
        }

        if (categoryId != null) {
            return resumeRepository.searchByCategory("", categoryId, pageable).map(this::mapToDto);
        }

        return resumeRepository.findByIsActiveTrue(pageable).map(this::mapToDto);
    }

    @Override
    public ResumeDto getById(Long id) {
        Resume resume = resumeRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        return mapToDto(resume);
    }

    @Override
    public List<ResumeDto> getByCategory(Long categoryId) {
        Category category = categoryRepository.getReferenceById(categoryId);
        return resumeRepository.findByCategory(category, Pageable.unpaged()).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public Page<ResumeDto> getByApplicant(Long applicantId, int page, int size) {
        User applicant = userRepository.getReferenceById(applicantId);
        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedTime").descending());
        return resumeRepository.findByApplicant(applicant, pageable).map(this::mapToDto);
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
        resume.setUpdatedTime(LocalDateTime.now());

        if (resumeDto.getExperiences() != null) {
            resumeDto.getExperiences().forEach(exp -> exp.setResume(resume));
            resume.getExperiences().clear();
            resume.getExperiences().addAll(resumeDto.getExperiences());
        }

        if (resumeDto.getEducations() != null) {
            resumeDto.getEducations().forEach(edu -> edu.setResume(resume));
            resume.getEducations().clear();
            resume.getEducations().addAll(resumeDto.getEducations());
        }

        if (resumeDto.getContacts() != null) {
            resumeDto.getContacts().forEach(contact -> contact.setResume(resume));
            resume.getContacts().clear();
            resume.getContacts().addAll(resumeDto.getContacts());
        }

        resumeRepository.save(resume);
        return mapToDto(resume);
    }

    @Override
    public void deleteResume(Long id) {
        resumeRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        resumeRepository.deleteById(id);
    }

    @Override
    public void toggleResumeStatus(Long id) {
        Resume resume = resumeRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
        resume.setIsActive(!resume.getIsActive());
        resume.setUpdatedTime(LocalDateTime.now());
        resumeRepository.save(resume);
    }

    @Override
    public List<ResumeDto> getActiveResumesByAuthorId(Long authorId) {
        List<Resume> resumes = resumeRepository.findByApplicantIdAndIsActiveTrue(authorId);

        return resumes.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private ResumeDto mapToDto(Resume resume) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

        String formattedDate = resume.getUpdatedTime() != null
                ? resume.getUpdatedTime().format(formatter)
                : "—";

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
                .updatedTimeFormatted(formattedDate)
                .categoryId(resume.getCategory() != null ? resume.getCategory().getId() : null)
                .build();
    }

    private User validateApplicantRole(Long applicantId) {
        User applicant = userRepository.findById(applicantId)
                .orElseThrow(UserNotFoundException::new);

        if (applicant.getAccountType() != AccountType.APPLICANT) {
            throw new BusinessValidationException
                    ("resume.applicant.role.invalid", "applicantId");
        }

        return applicant;
    }

    private void validateResumeRanges(ResumeDto dto) {
        if (dto.getSalaryTo() != null && dto.getSalaryFrom() != null
                && dto.getSalaryTo() < dto.getSalaryFrom()) {
            throw new BusinessValidationException
                    ("resume.salary.range.invalid", "salaryTo");
        }
    }
}