package org.zadints.zadintsapi.dto.user.response;

public record LoginDtoResponse(
        String username,
        long expiresIn
){
}
