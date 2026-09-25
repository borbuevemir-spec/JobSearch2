package kg.borbuev.jobsearch2.exception;

import java.util.NoSuchElementException;

public class ResourceNotFoundException extends NoSuchElementException {

    public ResourceNotFoundException() {
        super("Resource with the specified ID was not found");
    }

}