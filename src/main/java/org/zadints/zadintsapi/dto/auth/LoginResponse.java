package org.zadints.zadintsapi.dto.project.response;

public record LoginResponse (
        String username,
        long expiresIn
){
}
