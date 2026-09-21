package kg.borbuev.jobsearch2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VacancyDto {
    private Long id;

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

    @PositiveOrZero(message = "Experience from must be positive or zero")
    private Integer expFrom;

    @PositiveOrZero(message = "Experience to must be positive or zero")
    private Integer expTo;

    private Boolean isActive;

    private String experience;

    private LocalDateTime createdDate;

    private LocalDateTime updatedTime;

    public String getUpdatedTimeFormatted() {
        if (updatedTime == null) {
            return null;
        }
        return updatedTime.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        );
    }
}