package kg.borbuev.jobsearch2.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {
    private Long id;

    @NotNull(message = "{response.resume_id.required}")
    private Long resumeId;

    @NotNull(message = "{response.vacancy_id.required}")
    private Long vacancyId;

    private Boolean confirmation;
}