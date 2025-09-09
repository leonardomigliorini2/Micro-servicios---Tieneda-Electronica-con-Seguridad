package com.ApiGateway.Gateway.Security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    @Value("${security.jwt.private.Key}")
    private String SECRET_KEY;

    @Value("${security.jwt.user.generator}")
    private String ISSUER;

    private Algorithm algorithm;
    private JWTVerifier verifier;

    @PostConstruct
    public void init() {
        if (SECRET_KEY == null || SECRET_KEY.length() < 32) {
            throw new IllegalArgumentException("La SECRET_KEY debe tener al menos 32 caracteres");
        }
        algorithm = Algorithm.HMAC256(SECRET_KEY.getBytes());
        verifier = JWT.require(algorithm)
                .withIssuer(ISSUER)
                .build();
    }

    public DecodedJWT validarToken(String token) {
        try {
            return verifier.verify(token);
        } catch (JWTVerificationException e) {
            throw new JWTVerificationException("Token inválido en Gateway: " + e.getMessage());
        }
    }
}
