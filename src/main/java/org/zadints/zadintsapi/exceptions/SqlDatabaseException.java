package org.zadints.zadintsapi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class SqlDatabaseException extends RuntimeException {
    public SqlDatabaseException(String message) {
        super(message);
    }
}
