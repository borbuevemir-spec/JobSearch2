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

    @NotNull(message = "Resume ID is required to apply")
    private Long resumeId;

    @NotNull(message = "Vacancy ID is required to apply")
    private Long vacancyId;

    private Boolean confirmation;
}