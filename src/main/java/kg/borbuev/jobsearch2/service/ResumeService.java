package kg.borbuev.jobsearch2.service;

import kg.borbuev.jobsearch2.dto.ResumeDto;

import java.util.List;

public interface ResumeService {

    ResumeDto createResume(Long categoryId, Long applicantId, ResumeDto resumeDto);

    ResumeDto editResume(Long id, ResumeDto resumeDto);

    void deleteResume(Long id);

    List<ResumeDto> getResumesList();

    ResumeDto getById(Long id);

    List<ResumeDto> getByCategory(Long categoryId);

    List<ResumeDto> getByApplicant(Long applicantId);
}