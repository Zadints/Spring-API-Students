package org.zadints.zadintsapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zadints.zadintsapi.dto.auth.AuthResult;
import org.zadints.zadintsapi.dto.auth.LoginRequest;
import org.zadints.zadintsapi.dto.auth.LoginResponse;
import org.zadints.zadintsapi.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authServices;

    public AuthController(AuthService authServices) {
        this.authServices = authServices;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest dto){

        AuthResult result = authServices.login(dto);

        ResponseCookie cookie = ResponseCookie.
                from("access_token", result.accessToken()).
                httpOnly(true)
                .secure(true)
                .sameSite("Lax")
                .path("/")
                .maxAge(result.expiresIn())
                .build();

        return ResponseEntity.noContent()
                .header(
                        HttpHeaders.SET_COOKIE,
                        cookie.toString()
                )
                .build();
    }
}
