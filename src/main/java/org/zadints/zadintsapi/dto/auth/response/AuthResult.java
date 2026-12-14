package org.zadints.zadintsapi.dto.auth.response;

public record AuthResult(

        String accessToken,
        String uuid,
        long expiresIn
) {

}
