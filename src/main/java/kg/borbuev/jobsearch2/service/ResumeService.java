package kg.borbuev.jobsearch2.service;

import kg.borbuev.jobsearch2.dto.ResumeDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ResumeService {

    ResumeDto createResume(Long categoryId, Long applicantId, ResumeDto resumeDto);

    ResumeDto editResume(Long id, ResumeDto resumeDto);

    void deleteResume(Long id);

    ResumeDto getById(Long id);

    List<ResumeDto> getByCategory(Long categoryId);

    Page<ResumeDto> getResumesList(int page, int size, String sortBy, String direction, String search, Long categoryId);

    Page<ResumeDto> getByApplicant(Long applicantId, int page, int size);

    void toggleResumeStatus(Long id);

    List<ResumeDto> getActiveResumesByAuthorId(Long authorId);

}