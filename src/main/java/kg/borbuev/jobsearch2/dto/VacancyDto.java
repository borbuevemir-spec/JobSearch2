package kg.borbuev.jobsearch2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VacancyDto {
    private Long id;

    private Long categoryId;

    private Long authorId;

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

    @PositiveOrZero(message = "{vacancy.exp.from.positive}")
    private Integer expFrom;

    @PositiveOrZero(message = "{vacancy.exp.to.positive}")
    private Integer expTo;

    private Boolean isActive;

    private String experience;

    private LocalDateTime createdDate;

    private LocalDateTime updatedTime;

    private String updatedTimeFormatted;
}