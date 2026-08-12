package kg.borbuev.jobsearch2.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EducationInfo {
    private Long id;
    private Long resumeId;
    private String institution;
    private String program;
    private String degree;
    private LocalDate startedDate;
    private LocalDate endedDate;
}