package kg.borbuev.jobsearch2.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import kg.borbuev.jobsearch2.model.ContactInfo;
import kg.borbuev.jobsearch2.model.EducationInfo;
import kg.borbuev.jobsearch2.model.WorkExperienceInfo;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResumeDto {
    private Long id;

    private Long categoryId;

    @NotBlank(message = "{resume.vacancy.title.required}")
    @Size(max = 100, message = "{resume.vacancy.title.max}")
    private String title;

    @NotBlank(message = "{resume.vacancy.description.required}")
    private String description;

    @NotBlank(message = "{resume.vacancy.city.required}")
    private String city;

    @PositiveOrZero(message = "{resume.vacancy.salary.from.positive}")
    private Integer salaryFrom;

    @PositiveOrZero(message = "{resume.vacancy.salary.to.positive}")
    private Integer salaryTo;

    private Boolean isActive;

    private List<@Valid WorkExperienceInfo> experiences;

    private List<@Valid EducationInfo> educations;

    @Valid
    private List<ContactInfo> contacts;

    private LocalDateTime updatedTime;

    private LocalDateTime createdDate;

    private String updatedTimeFormatted;
}