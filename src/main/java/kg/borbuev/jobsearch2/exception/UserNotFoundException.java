package kg.borbuev.jobsearch2.exception;

import java.util.NoSuchElementException;

public class UserNotFoundException extends NoSuchElementException {

    public UserNotFoundException() {
        super("User not found");
    }

}