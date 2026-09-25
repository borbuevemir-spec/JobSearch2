package kg.borbuev.jobsearch2.controller.api;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.VacancyDto;
import kg.borbuev.jobsearch2.service.ResponseService;
import kg.borbuev.jobsearch2.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacancies")
@RequiredArgsConstructor
@Validated
public class VacancyController {

    private final VacancyService vacancyService;
    private final ResponseService responseService;

    @PostMapping
    public ResponseEntity<VacancyDto> create(@RequestParam Long categoryId,
                                             @RequestParam Long authorId,
                                             @Valid @RequestBody VacancyDto vacancyDto) {
        VacancyDto createdVacancy = vacancyService.createVacancy(categoryId, authorId, vacancyDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVacancy);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VacancyDto> edit(@PathVariable Long id,
                                           @Valid @RequestBody VacancyDto vacancyDto) {
        return ResponseEntity.ok(vacancyService.editVacancy(id, vacancyDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vacancyService.deleteVacancy(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<VacancyDto>> getAll() {
        return ResponseEntity.ok(vacancyService.getVacanciesList());
    }

    @GetMapping("/active")
    public ResponseEntity<Page<VacancyDto>> getActiveVacancies(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sortBy", defaultValue = "updatedTime") String sortBy,
            @RequestParam(value = "direction", defaultValue = "desc") String direction,
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "categoryId", required = false) Long categoryId) {

        Page<VacancyDto> activeVacancies =
                vacancyService.getActiveVacancies(page, size, sortBy, direction, search, categoryId);

        return ResponseEntity.ok(activeVacancies);
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<VacancyDto>> getByCategory(@PathVariable Long id) {
        return ResponseEntity.ok(vacancyService.getByCategory(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VacancyDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vacancyService.getById(id));
    }

    @GetMapping("/responded/{id}")
    public ResponseEntity<List<VacancyDto>> getRespondedByUserId(@PathVariable Long id) {
        return ResponseEntity.ok(responseService.getRespondedByUserId(id));
    }
}