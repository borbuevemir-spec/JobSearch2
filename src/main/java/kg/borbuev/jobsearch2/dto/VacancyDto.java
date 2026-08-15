package kg.borbuev.jobsearch2.dto;

import lombok.Data;

@Data
public class VacancyDto {
    private Long id;
    private String title;
    private String description;
    private String city;
    private Integer salaryFrom;
    private Integer salaryTo;
    private String experience;
}