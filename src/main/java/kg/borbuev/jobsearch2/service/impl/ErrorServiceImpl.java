package kg.borbuev.jobsearch2.service.impl;

import jakarta.validation.ConstraintViolation;
import kg.borbuev.jobsearch2.exception.BusinessValidationException;
import kg.borbuev.jobsearch2.exception.EmailUniquenessException;
import kg.borbuev.jobsearch2.exception.ErrorResponseBody;
import kg.borbuev.jobsearch2.exception.PhoneNumberUniquenessException;
import kg.borbuev.jobsearch2.service.ErrorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ErrorServiceImpl implements ErrorService {

    @Override
    public ErrorResponseBody makeResponse(BindingResult result) {
        Map<String, List<String>> reasons = new HashMap<>();
        result.getFieldErrors().stream()
                .filter(e -> e.getDefaultMessage() != null)
                .forEach(e -> reasons.computeIfAbsent(e.getField(), k -> new ArrayList<>())
                        .add(e.getDefaultMessage()));

        return ErrorResponseBody.builder()
                .title("Validation error")
                .reasons(reasons)
                .build();
    }

    @Override
    public ErrorResponseBody makeResponse(Set<ConstraintViolation<?>> violations) {
        Map<String, List<String>> reasons = new HashMap<>();

        for (ConstraintViolation<?> violation : violations) {
            String paramName = violation.getPropertyPath().toString();

            if (paramName.contains(".")) {
                paramName = paramName.substring(paramName.lastIndexOf(".") + 1);
            }

            reasons.computeIfAbsent(paramName, k -> new ArrayList<>())
                    .add(violation.getMessage());
        }

        return ErrorResponseBody.builder()
                .title("Validation error")
                .reasons(reasons)
                .build();
    }

    @Override
    public ErrorResponseBody makeResponse(Exception e) {
        Map<String, List<String>> reasons = new HashMap<>();
        String title = "Validation error";

        if (e instanceof BusinessValidationException businessException) {
            title = "Business Validation Error";
            reasons.put(businessException.getField(), List.of(businessException.getMessage()));

        } else if (e instanceof EmailUniquenessException) {
            title = "Unique Constraint Error";
            reasons.put("email", List.of(e.getMessage()));

        } else if (e instanceof PhoneNumberUniquenessException) {
            title = "Unique Constraint Error";
            reasons.put("phone", List.of(e.getMessage()));

        } else if (e.getMessage() != null && e.getMessage().contains(":")) {
            String[] parts = e.getMessage().split(":", 2);
            reasons.put(parts[0], List.of(parts[1]));

        } else {
            title = "Resource Error";
            reasons.put("Exceptions", List.of(e.getMessage() != null ? e.getMessage() : "Unknown Error"));
        }

        return ErrorResponseBody.builder()
                .title(title)
                .reasons(reasons)
                .build();
    }
}