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
import java.time.format.DateTimeFormatter;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResumeDto {
    private Long id;

    private Long categoryId;

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "City is required")
    private String city;

    @PositiveOrZero(message = "Salary from must be positive or zero")
    private Integer salaryFrom;

    @PositiveOrZero(message = "Salary to must be positive or zero")
    private Integer salaryTo;

    private Boolean isActive;

    private List<@Valid WorkExperienceInfo> experiences;

    private List<@Valid EducationInfo> educations;

    @Valid
    private List<ContactInfo> contacts;

    private LocalDateTime updatedTime;

    private LocalDateTime createdDate;

    public String getUpdatedTimeFormatted() {
        if (updatedTime == null) {
            return null;
        }
        return updatedTime.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        );
    }
}