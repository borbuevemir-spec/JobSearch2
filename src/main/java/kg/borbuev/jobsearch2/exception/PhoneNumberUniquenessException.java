package kg.borbuev.jobsearch2.exception;

public class PhoneNumberUniquenessException extends RuntimeException {

    public PhoneNumberUniquenessException() {
        super("User with this phone number already exists");
    }

}