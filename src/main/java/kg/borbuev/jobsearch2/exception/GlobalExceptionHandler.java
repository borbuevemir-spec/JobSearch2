package kg.borbuev.jobsearch2.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler({
            UserNotFoundException.class,
            ResourceNotFoundException.class,
            NoSuchElementException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    private String handleNotFound(HttpServletRequest request, Model model) {
        model.addAttribute("status", HttpStatus.NOT_FOUND.value());
        model.addAttribute("reason", HttpStatus.NOT_FOUND.getReasonPhrase());
        model.addAttribute("details", request);
        return "error";
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleValidation(HttpServletRequest request,
                                   Model model,
                                   MethodArgumentNotValidException e) {
        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());

        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        model.addAttribute("reason",
                message.isEmpty() ? HttpStatus.BAD_REQUEST.getReasonPhrase() : message);
        model.addAttribute("details", request);
        return "error";
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    private String constraintViolationHandler(HttpServletRequest request,
                                              Model model,
                                              ConstraintViolationException e) {
        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());

        String message = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));

        model.addAttribute("reason",
                message.isEmpty() ? HttpStatus.BAD_REQUEST.getReasonPhrase() : message);
        model.addAttribute("details", request);
        return "error";
    }

    @ExceptionHandler({
            IllegalArgumentException.class,
            BusinessValidationException.class,
            EmailUniquenessException.class,
            PhoneNumberUniquenessException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    private String handleBusinessErrors(HttpServletRequest request, Model model, Exception e) {
        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());

        String message = (e != null && e.getMessage() != null) ? e.getMessage() :
                messageSource.getMessage("error.business.default", null, request.getLocale());

        model.addAttribute("reason", message);
        model.addAttribute("details", request);
        return "error";
    }
}