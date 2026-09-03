package kg.borbuev.jobsearch2.dto;

import kg.borbuev.jobsearch2.model.EducationInfo;
import kg.borbuev.jobsearch2.model.WorkExperienceInfo;
import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResumeDto {
    private Long id;
    private String title;
    private String description;
    private String city;
    private Integer salaryFrom;
    private Integer salaryTo;
    private Boolean isActive;
    private List<WorkExperienceInfo> experiences;
    private List<EducationInfo> educations;
}