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
public class Resume {
    private Long id;
    private Long categoryId;
    private Long applicantId;
    private String name;
    private Float salary;
    private Boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}