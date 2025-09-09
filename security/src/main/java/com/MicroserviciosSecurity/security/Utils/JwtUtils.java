package com.MicroserviciosSecurity.security.Utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class JwtUtils {
    @Value("${security.jwt.private.Key}")
    private String privateKey;
    @Value("${security.jwt.user.generator}")
    private String usergenerator;

    public String createToken(Authentication authentication){
        Algorithm algorithm= Algorithm.HMAC256(privateKey);
        String username;
        Object principal=authentication.getPrincipal();
        if (principal instanceof org.springframework.security.core.userdetails.UserDetails) {
            username = ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
        } else {
            username = principal.toString();
        }

        String authorities = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        String jwtToken= JWT.create()
                .withIssuer(this.usergenerator)
                .withSubject(username)
                .withClaim("authorities",authorities)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis()+(60*60*1000)))
                .withJWTId(UUID.randomUUID().toString())
                .withNotBefore(new Date())
                .sign(algorithm);
                return jwtToken;
    }
    public DecodedJWT validateToken(String token){
        try {
            Algorithm algorithm=Algorithm.HMAC256(privateKey);
            JWTVerifier verifier=JWT.require(algorithm)
                    .withIssuer(this.usergenerator)
                    .build();
            DecodedJWT decodedJWT= verifier.verify(token);
            return decodedJWT;
        }catch (JWTVerificationException exception){
            throw  new JWTVerificationException("Inavalid Token");
        }
    }
    public String extractUsername(DecodedJWT decodedJWT){
        return decodedJWT.getSubject().toString();
    }
    public Claim getSpecificClaim(DecodedJWT decodedJWT, String claimName){
        return decodedJWT.getClaim(claimName);
    }
    public Map<String, Claim> returnAllClaims(DecodedJWT decodedJWT){
      return decodedJWT.getClaims();
    }
}
