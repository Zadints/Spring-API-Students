package org.zadints.zadintsapi.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Date;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class JwtUtils {
    @Value("${jwt.private.key}")
    private Resource privateKeyResource;

    @Value("${jwt.public.key}")
    private Resource publicKeyResource;

    private RSAPrivateKey privateKey;
    private RSAPublicKey publicKey;
    private String ISSUER_GENERATOR = "zadintsAPi";

    public String createToke(Authentication authentication){

        try {
            ConverterKey<RSAPrivateKey> privateConverterKey = new ConverterKey<>();
            privateKey = privateConverterKey.convert(privateKeyResource, RSAPrivateKey.class);

            ConverterKey<RSAPublicKey> publicConverterKey = new ConverterKey<>();
            publicKey = publicConverterKey.convert(privateKeyResource, RSAPublicKey.class);
        }catch (Exception e){
            throw new JWTCreationException("Error al convertir keys", e);
        }

        Algorithm algorithm = Algorithm.RSA256(publicKey, privateKey);

        String username = authentication.getName();
        String authorities = authentication.getAuthorities()
                .stream()
                .map( grantedAuthority -> grantedAuthority.getAuthority())
                .collect(Collectors.joining());


        String token = JWT.create()
                .withIssuer(ISSUER_GENERATOR)
                .withSubject(username)
                .withClaim("Authorities", authorities)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + 1800000))
                .withJWTId(UUID.randomUUID().toString())
                .withNotBefore(new Date(System.currentTimeMillis()))
                .sign(algorithm);

        return token;
    }


    public DecodedJWT validateToken(String token){
        try {
            Algorithm algorithm = Algorithm.RSA256(publicKey, privateKey);

            JWTVerifier verifier = JWT.require(algorithm).withIssuer(ISSUER_GENERATOR).build();
            DecodedJWT decodedJWT = verifier.verify(token);

            return decodedJWT;
        }catch (JWTVerificationException ex){
            throw new JWTVerificationException("Token invalid, no authorized");
        }
    }

    public String extractUsername(DecodedJWT decodedJWT){
        return decodedJWT.getSubject();
    }

    public Claim getSpecificClaim(DecodedJWT decodedJWT, String claim){
        return decodedJWT.getClaim(claim);
    }

}
