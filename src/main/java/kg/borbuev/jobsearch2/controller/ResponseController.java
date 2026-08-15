package kg.borbuev.jobsearch2.controller;

import kg.borbuev.jobsearch2.dto.ResponseDto;
import kg.borbuev.jobsearch2.dto.UserDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/responses")
public class ResponseController {

    @PostMapping
    public ResponseEntity<ResponseDto> respondToVacancy(@RequestBody ResponseDto responseDto) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/vacancy/{vacancyId}")
    public ResponseEntity<List<UserDto>> getRespondedApplicantsToVacancy(@PathVariable Long vacancyId) {
        return ResponseEntity.status(HttpStatus.OK).body(new ArrayList<>());
    }
}