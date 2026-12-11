
package com.nimblu.auth.service.impl;

import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.nimblu.auth.entity.User;
import com.nimblu.auth.entity.Role;
import com.nimblu.auth.service.JwtService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtServiceImpl implements JwtService {

    private final SecretKey secretKey;
    private final long expirationTime;
    private final long refreshExpirationTime;

    public JwtServiceImpl(
            @Value("${app.security.jwt.secret}") String secret,
            @Value("${app.security.jwt.access-token-expiration-ms}") long expirationTime,
            @Value("${app.security.jwt.refresh-token-expiration-ms}") long refreshExpirationTime) {

        this.secretKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret));

        this.expirationTime = expirationTime;
        this.refreshExpirationTime = refreshExpirationTime;
    }

    @Override
    public String generateAccessToken(User user) {

        long currentTime = System.currentTimeMillis();

        List<String> roles = user.getRoles()
                .stream()
                .map(Role::getRoleCode)
                .toList();

        return Jwts.builder()
                .subject(user.getEmail())
                .claim("roles", roles)
                .claim("tokenType", "ACCESS")
                .issuedAt(new Date(currentTime))
                .expiration(new Date(currentTime + expirationTime))
                .signWith(secretKey)
                .compact();
    }

    @Override
    public String generateRefreshToken(User user) {

        long currentTime = System.currentTimeMillis();

        return Jwts.builder()
                .subject(user.getEmail())
                .claim("tokenType", "REFRESH")
                .issuedAt(new Date(currentTime))
                .expiration(new Date(currentTime + refreshExpirationTime))
                .signWith(secretKey)
                .compact();
    }

    @Override
    public boolean validateToken(String token) {

        try {
            Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token);

            return true;

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public boolean validateRefreshToken(String token) {

        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            return "REFRESH".equals(
                    claims.get("tokenType", String.class));

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public String extractUsername(String token) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    @Override
    public List<String> extractRoles(String token) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("roles", List.class);
    }

    
    

		@Override
		public Date extractExpiration(String token) 
		{
		
		    return Jwts.parser()
		            .verifyWith(secretKey)
		            .build()
		            .parseSignedClaims(token)
		            .getPayload()
		            .getExpiration();
		}

}
