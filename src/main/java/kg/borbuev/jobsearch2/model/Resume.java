package kg.borbuev.jobsearch2.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Resume {
    private Long id;
    private Long categoryId;
    private Long applicantId;
    private String title;
    private String description;
    private String city;
    private Integer salaryFrom;
    private Integer salaryTo;
    private Boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
    private List<WorkExperienceInfo> experiences;
    private List<EducationInfo> educations;
    private List<ContactInfo> contacts;
}