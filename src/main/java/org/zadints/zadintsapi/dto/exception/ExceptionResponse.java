package org.zadints.zadintsapi.dto.exception;

public record ExceptionResponse(
        String description,
        int status
) {}
