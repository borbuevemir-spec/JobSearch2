package kg.borbuev.jobsearch2.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vacancy {
    private Long id;
    private Long categoryId;
    private Long authorId;
    private String title;
    private String description;
    private String city;
    private Integer salaryFrom;
    private Integer salaryTo;
    private Integer expFrom;
    private Integer expTo;
    private Boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}