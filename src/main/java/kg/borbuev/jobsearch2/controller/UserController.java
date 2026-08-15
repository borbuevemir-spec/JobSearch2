package kg.borbuev.jobsearch2.controller;

import kg.borbuev.jobsearch2.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    @PostMapping
    public ResponseEntity<UserDto> register(@RequestBody UserDto userDto) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/applicants")
    public ResponseEntity<List<UserDto>> getApplicants(@RequestParam(name = "query") String query) {
        return ResponseEntity.status(HttpStatus.OK).body(new ArrayList<>());
    }

    @GetMapping("/employers")
    public ResponseEntity<List<UserDto>> getEmployers(@RequestParam(name = "query") String query) {
        return ResponseEntity.status(HttpStatus.OK).body(new ArrayList<>());
    }

    @PostMapping("/avatar")
    public ResponseEntity<Void> uploadAvatar(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}