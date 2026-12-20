package org.zadints.zadintsapi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//@ResponseStatus(HttpStatus.CONFLICT)
public class ProjectAnreadyExistException extends RuntimeException {
    public ProjectAnreadyExistException(String message) {
        super(message);
    }
}
