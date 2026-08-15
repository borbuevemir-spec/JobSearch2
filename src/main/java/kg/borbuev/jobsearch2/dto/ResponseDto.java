package kg.borbuev.jobsearch2.dto;

import lombok.Data;

@Data
public class ResponseDto {
    private Long id;
    private Long resumeId;
    private Long vacancyId;
    private String description;
}