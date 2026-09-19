package kg.borbuev.jobsearch2.controller.api;

import jakarta.validation.Valid;
import kg.borbuev.jobsearch2.dto.ResumeDto;
import kg.borbuev.jobsearch2.service.ResumeService;
import lombok.RequiredArgsConstructor;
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
    public ResponseEntity<ResumeDto> create(@RequestParam Long categoryId, @RequestParam Long applicantId, @Valid @RequestBody ResumeDto resumeDto) {
        ResumeDto createdResume = resumeService.createResume(categoryId, applicantId, resumeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdResume);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResumeDto> edit(@PathVariable Long id, @Valid @RequestBody ResumeDto resumeDto) {
        return ResponseEntity.ok(resumeService.editResume(id, resumeDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        resumeService.deleteResume(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ResumeDto>> getAll() {
        return ResponseEntity.ok(resumeService.getResumesList());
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
    public ResponseEntity<List<ResumeDto>> getByApplicant(@PathVariable Long id) {
        return ResponseEntity.ok(resumeService.getByApplicant(id));
    }
}