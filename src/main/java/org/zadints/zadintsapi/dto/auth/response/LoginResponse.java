package org.zadints.zadintsapi.dto.auth.response;

public record LoginResponse (
        String username,
        long expiresIn
){
}
