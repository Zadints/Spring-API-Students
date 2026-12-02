package org.zadints.zadintsapi.model.entitie;

public record AuthResult(

        String accessToken,
        String uuid,
        long expiresIn
) {

}
