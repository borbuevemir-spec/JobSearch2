package kg.borbuev.jobsearch2.exception;

import jakarta.validation.ConstraintViolationException;
import kg.borbuev.jobsearch2.service.ErrorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final ErrorService errorService;

    @ExceptionHandler(UserNotFoundException.class)
    private ResponseEntity<ErrorResponseBody> userNotFoundExceptionHandler(UserNotFoundException e) {
        return new ResponseEntity<>(errorService.makeResponse(e), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    private ResponseEntity<ErrorResponseBody> validationHandler(MethodArgumentNotValidException e) {
        return new ResponseEntity<>(errorService.makeResponse(e.getBindingResult()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    private ResponseEntity<ErrorResponseBody> constraintViolationHandler(ConstraintViolationException e) {
        return new ResponseEntity<>(errorService.makeResponse(e.getConstraintViolations()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    private ResponseEntity<ErrorResponseBody> handleIllegalArgument(IllegalArgumentException e) {
        return new ResponseEntity<>(errorService.makeResponse(e), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BusinessValidationException.class)
    private ResponseEntity<ErrorResponseBody> handleBusinessValidation(BusinessValidationException e) {
        return new ResponseEntity<>(errorService.makeResponse(e), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    private ResponseEntity<ErrorResponseBody> resourceNotFoundExceptionHandler(ResourceNotFoundException e) {
        return new ResponseEntity<>(errorService.makeResponse(e), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EmailUniquenessException.class)
    private ResponseEntity<ErrorResponseBody> handleEmailUniquenessException(EmailUniquenessException e) {
        return new ResponseEntity<>(errorService.makeResponse(e), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PhoneNumberUniquenessException.class)
    private ResponseEntity<ErrorResponseBody> handlePhoneNumberUniquenessException(PhoneNumberUniquenessException e) {
        return new ResponseEntity<>(errorService.makeResponse(e), HttpStatus.CONFLICT);
    }
}