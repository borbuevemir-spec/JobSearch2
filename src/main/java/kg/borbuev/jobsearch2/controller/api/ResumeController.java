package kg.borbuev.jobsearch2.controller.api;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
@Validated
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping
    public ResponseEntity<ResumeDto> create(@RequestParam Long categoryId,
                                            @RequestParam Long applicantId,
                                            @Valid @RequestBody ResumeDto resumeDto) {
        ResumeDto createdResume = resumeService.createResume(categoryId, applicantId, resumeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdResume);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResumeDto> edit(@PathVariable Long id,
                                          @Valid @RequestBody ResumeDto resumeDto) {
        return ResponseEntity.ok(resumeService.editResume(id, resumeDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        resumeService.deleteResume(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<ResumeDto>> getAll(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sortBy", defaultValue = "updatedTime") String sortBy,
            @RequestParam(value = "direction", defaultValue = "desc") String direction,
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "categoryId", required = false) Long categoryId) {

        Page<ResumeDto> resumesPage =
                resumeService.getResumesList(page, size, sortBy, direction, search, categoryId);

        return ResponseEntity.ok(resumesPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResumeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(resumeService.getById(id));
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<ResumeDto>> getByCategory(@PathVariable Long id) {
        return ResponseEntity.ok(resumeService.getByCategory(id));
    }

    @GetMapping("/applicant/{id}")
    public ResponseEntity<Page<ResumeDto>> getByApplicant(
            @PathVariable Long id,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Page<ResumeDto> resumesPage =
                resumeService.getByApplicant(id, page, size);

        return ResponseEntity.ok(resumesPage);
    }
}