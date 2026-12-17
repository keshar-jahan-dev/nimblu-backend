
package com.nimblu.catalog.security;

import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenService {

    private final SecretKey secretKey;

    public JwtTokenService(
            @Value("${app.security.jwt.secret}") String secret) {

        this.secretKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    public boolean validateAccessToken(String token) {

        try {
            Claims claims = extractClaims(token);

            return "ACCESS".equals(
                        claims.get("tokenType", String.class))
                    && claims.getSubject() != null
                    && !claims.getSubject().isBlank()
                    && extractRolesFromClaims(claims) != null;

        } catch (JwtException | IllegalArgumentException exception) {
            return false;
        }
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public List<String> extractRoles(String token) {
        return extractRolesFromClaims(extractClaims(token));
    }

    private Claims extractClaims(String token) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private List<String> extractRolesFromClaims(Claims claims) {

        Object roles = claims.get("roles");

        if (!(roles instanceof List<?> roleList)) {
            return null;
        }

        if (roleList.isEmpty()
                || roleList.stream()
                    .anyMatch(role -> !(role instanceof String))) {
            return null;
        }

        return roleList.stream()
                .map(String.class::cast)
                .toList();
    }
}
