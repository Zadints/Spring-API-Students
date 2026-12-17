package org.zadints.zadintsapi.dto.user.response;

public record AuthDtoResult(

        String accessToken,
        String uuid,
        long expiresIn
) {

}
