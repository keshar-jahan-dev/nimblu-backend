
package com.nimblu.auth.service;

import java.util.List;
import com.nimblu.auth.entity.User;

public interface JwtService {

    String generateAccessToken(User user);

    boolean validateToken(String token);

    String extractUsername(String token);

    List<String> extractRoles(String token);
}
