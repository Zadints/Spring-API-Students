package org.zadints.zadintsapi.dto.auth;

public record AuthResult(

        String accessToken,
        String uuid,
        long expiresIn
) {

}
