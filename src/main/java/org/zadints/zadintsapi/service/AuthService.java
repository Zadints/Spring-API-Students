package org.zadints.zadintsapi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.zadints.zadintsapi.dto.auth.AuthResult;
import org.zadints.zadintsapi.dto.auth.LoginRequest;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final long expiration;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            @Value("${jwt.expiration}") long expiration) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.expiration = expiration;
    }

    public AuthResult login(LoginRequest dto) {

        Authentication request =
                UsernamePasswordAuthenticationToken
                        .unauthenticated(
                                dto.email(),
                                dto.password()
                        );

        Authentication authentication =
                authenticationManager.authenticate(request);

        String token =
                jwtService.generateToken(authentication);

        return new AuthResult(
                token,
                authentication.getName(),
                expiration
        );
    }
}
