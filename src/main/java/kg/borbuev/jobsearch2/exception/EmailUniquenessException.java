package kg.borbuev.jobsearch2.exception;

public class EmailUniquenessException extends RuntimeException {

    public EmailUniquenessException() {
        super("User with this email already exists");
    }

}