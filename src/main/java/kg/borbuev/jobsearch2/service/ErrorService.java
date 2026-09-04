package kg.borbuev.jobsearch2.service;

import jakarta.validation.ConstraintViolation;
import kg.borbuev.jobsearch2.exception.ErrorResponseBody;
import org.springframework.validation.BindingResult;

import java.util.Set;

public interface ErrorService {
    ErrorResponseBody makeResponse(BindingResult result);

    ErrorResponseBody makeResponse(Set<ConstraintViolation<?>> violations);

    ErrorResponseBody makeResponse(Exception e);
}