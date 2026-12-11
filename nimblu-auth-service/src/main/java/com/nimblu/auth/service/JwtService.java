
package com.nimblu.auth.service;

import java.util.Date;
import java.util.List;

import com.nimblu.auth.entity.User;

public interface JwtService {

    String generateAccessToken(User user);

    String generateRefreshToken(User user);

    boolean validateToken(String token);

    boolean validateRefreshToken(String token);

    String extractUsername(String token);

    List<String> extractRoles(String token);

    Date extractExpiration(String token);
}
