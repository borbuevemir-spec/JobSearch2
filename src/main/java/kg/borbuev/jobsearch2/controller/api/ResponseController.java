package kg.borbuev.jobsearch2.controller.api;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResponseDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.service.ResponseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/responses")
@RequiredArgsConstructor
@Validated
public class ResponseController {

    private final ResponseService responseService;

    @PostMapping
    public ResponseEntity<ResponseDto> respondToVacancy(@Valid @RequestBody ResponseDto responseDto) {
        ResponseDto response = responseService.respondToVacancy(responseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<VacancyDto>> getRespondedVacanciesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(responseService.getRespondedByUserId(userId));
    }

    @GetMapping("/vacancy/{vacancyId}/applicants")
    public ResponseEntity<List<UserDto>> getApplicantsByVacancyId(@PathVariable Long vacancyId) {
        return ResponseEntity.ok(responseService.getApplicantsByVacancyId(vacancyId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(responseService.getById(id));
    }

    @GetMapping("/vacancy/{vacancyId}")
    public ResponseEntity<List<ResponseDto>> getResponsesByVacancyId(@PathVariable Long vacancyId) {
        return ResponseEntity.ok(responseService.getByVacancyId(vacancyId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResponse(@PathVariable Long id) {
        responseService.deleteResponse(id);
        return ResponseEntity.noContent().build();
    }
}