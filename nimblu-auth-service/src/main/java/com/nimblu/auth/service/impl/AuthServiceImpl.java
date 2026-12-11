
package com.nimblu.auth.service.impl;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nimblu.auth.dto.ForgotPasswordRequestDto;
import com.nimblu.auth.dto.LoginRequestDto;
import com.nimblu.auth.dto.LoginResponseDto;
import com.nimblu.auth.dto.RefreshTokenRequestDto;
import com.nimblu.auth.dto.ResetPasswordRequestDto;
import com.nimblu.auth.entity.RefreshToken;
import com.nimblu.auth.entity.User;
import com.nimblu.auth.repository.RefreshTokenRepository;
import com.nimblu.auth.repository.UserRepository;
import com.nimblu.auth.service.AuthService;
import com.nimblu.auth.service.JwtService;
import com.nimblu.auth.service.RefreshTokenHashService;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;

import com.nimblu.auth.entity.PasswordResetToken;
import com.nimblu.auth.repository.PasswordResetTokenRepository;
import com.nimblu.auth.service.ResendEmailService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenHashService refreshTokenHashService;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final ResendEmailService resendEmailService;

    @Value("${app.frontend.reset-password-url:http://localhost:3000/reset-password}")
    private String resetPasswordUrl;

    private static final int RESET_TOKEN_EXPIRY_MINUTES = 15;
    
    

    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            RefreshTokenRepository refreshTokenRepository,
            RefreshTokenHashService refreshTokenHashService,
            PasswordResetTokenRepository passwordResetTokenRepository,
            ResendEmailService resendEmailService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenHashService = refreshTokenHashService;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.resendEmailService = resendEmailService;
    }

    @Override
    @Transactional
    public LoginResponseDto login(LoginRequestDto request) {

        String email = request.getEmail().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new BadCredentialsException("Invalid email or password"));

        if (!user.isActive()) {
            throw new AccessDeniedException(
                "Your account is deactivated. Please contact support.");
        }

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        saveRefreshToken(user, refreshToken);

        return new LoginResponseDto(
                accessToken,
                "Bearer",
                900,
                refreshToken
        );
    }

    @Override
    @Transactional
    public LoginResponseDto refreshToken(RefreshTokenRequestDto request) {

        if (request == null || request.getRefreshToken() == null
                || request.getRefreshToken().isBlank()) {
            throw new BadCredentialsException("Refresh token is required");
        }

        String token = request.getRefreshToken();

        if (!jwtService.validateRefreshToken(token)) {
            throw new BadCredentialsException(
                    "Invalid or expired refresh token");
        }

        String tokenHash = refreshTokenHashService.hashToken(token);

        RefreshToken storedToken = refreshTokenRepository
                .findByTokenHashForUpdate(tokenHash)
                .orElseThrow(() ->
                    new BadCredentialsException(
                        "Refresh token not found or already revoked"));

        LocalDateTime now = LocalDateTime.now();

        if (storedToken.isRevoked()
                || !storedToken.getExpiresAt().isAfter(now)) {
            throw new BadCredentialsException(
                    "Refresh token is expired or revoked");
        }

        String email = jwtService.extractUsername(token);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new BadCredentialsException("Invalid refresh token"));

        if (!storedToken.getUser().getId().equals(user.getId())) {
            throw new BadCredentialsException("Invalid refresh token");
        }

        if (!user.isActive()) {
            throw new AccessDeniedException(
                "Your account is deactivated. Please contact support.");
        }

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            throw new BadCredentialsException("Invalid refresh token");
        }

        // Revoke the old refresh token
        storedToken.setRevoked(true);
        storedToken.setRevokedAt(now);
        refreshTokenRepository.save(storedToken);

        // Generate new tokens
        String newAccessToken = jwtService.generateAccessToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);

        // Store the new refresh token hash
        saveRefreshToken(user, newRefreshToken);

        return new LoginResponseDto(
                newAccessToken,
                "Bearer",
                900,
                newRefreshToken
        );
    }

    private void saveRefreshToken(User user, String rawToken) {

        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setUser(user);
        refreshToken.setTokenHash(
                refreshTokenHashService.hashToken(rawToken));

        LocalDateTime expiry = jwtService.extractExpiration(rawToken)
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        refreshToken.setExpiresAt(expiry);

        refreshTokenRepository.save(refreshToken);
    }

    
    

@Override
@Transactional
public void logout(String refreshToken) {

    if (refreshToken == null || refreshToken.isBlank()) {
        throw new BadCredentialsException("Refresh token is required");
    }

    if (!jwtService.validateRefreshToken(refreshToken)) {
        throw new BadCredentialsException("Invalid or expired refresh token");
    }

    String tokenHash = refreshTokenHashService.hashToken(refreshToken);

    RefreshToken storedToken = refreshTokenRepository
            .findByTokenHashForUpdate(tokenHash)
            .orElseThrow(() ->
                new BadCredentialsException("Refresh token not found"));

    if (!storedToken.isRevoked()) {
        storedToken.setRevoked(true);
        storedToken.setRevokedAt(LocalDateTime.now());

        refreshTokenRepository.save(storedToken);
    }
}




// forgot password


@Override
@Transactional
public void forgotPassword(ForgotPasswordRequestDto request) {

    String email = request.getEmail().trim().toLowerCase();

    User user = userRepository.findByEmail(email).orElse(null);

    // Do not reveal whether an email exists
    if (user == null || !user.isActive()) {
        return;
    }

    // Invalidate previous reset tokens
    passwordResetTokenRepository
            .deleteAllByUserUserCode(user.getUserCode());

    // Generate secure random token
    byte[] randomBytes = new byte[32];
    new SecureRandom().nextBytes(randomBytes);

    String rawToken = Base64.getUrlEncoder()
            .withoutPadding()
            .encodeToString(randomBytes);

    // Store only token hash
    PasswordResetToken resetToken = new PasswordResetToken();

    resetToken.setUser(user);
    resetToken.setTokenHash(
            refreshTokenHashService.hashToken(rawToken));

    resetToken.setExpiresAt(
            LocalDateTime.now().plusMinutes(
                    RESET_TOKEN_EXPIRY_MINUTES));

    passwordResetTokenRepository.save(resetToken);

    // Send reset email
    String resetLink = resetPasswordUrl + "?token=" + rawToken;

    resendEmailService.sendPasswordResetEmail(
            user.getEmail(),
            resetLink);
}





// reset password



@Override
@Transactional
public void resetPassword(ResetPasswordRequestDto request) {

    if (request == null || request.getToken() == null
            || request.getToken().isBlank()) {
        throw new BadCredentialsException("Reset token is required");
    }

    String tokenHash = refreshTokenHashService
            .hashToken(request.getToken());

    PasswordResetToken resetToken = passwordResetTokenRepository
            .findByTokenHashForUpdate(tokenHash)
            .orElseThrow(() ->
                    new BadCredentialsException(
                            "Invalid or expired reset token"));

    LocalDateTime now = LocalDateTime.now();

    if (resetToken.isUsed()
            || !resetToken.getExpiresAt().isAfter(now)) {
        throw new BadCredentialsException(
                "Invalid or expired reset token");
    }

    User user = resetToken.getUser();

    if (!user.isActive()) {
        throw new BadCredentialsException(
                "Password reset is not available");
    }

    // Update password using BCrypt
    user.setPassword(
            passwordEncoder.encode(request.getNewPassword()));

    userRepository.save(user);
    
 // Revoke all existing refresh-token sessions
    refreshTokenRepository.revokeAllActiveByUserId(
            user.getId(),
            now
    );

    // Mark token as used
    resetToken.setUsed(true);

    passwordResetTokenRepository.save(resetToken);
}

	
	
	
	
}
