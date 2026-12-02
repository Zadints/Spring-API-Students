package org.zadints.zadintsapi.dto.auth;

public record LoginResponse (
        String username,
        long expiresIn
){
}
