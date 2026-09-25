package kg.borbuev.jobsearch2.exception;

import lombok.Getter;

@Getter
public class BusinessValidationException extends RuntimeException {

    private final String field;

    public BusinessValidationException(String message, String field) {
        super(message);
        this.field = field;
    }

}