
package com.nimblu.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimblu.auth.dto.LoginRequestDto;
import com.nimblu.auth.dto.LoginResponseDto;
import com.nimblu.auth.dto.RefreshTokenRequestDto;
import com.nimblu.auth.dto.RegisterRequestDto;
import com.nimblu.auth.dto.UserResponseDto;
import com.nimblu.auth.service.AuthService;
import com.nimblu.auth.service.UserService;
import com.nimblu.auth.dto.ForgotPasswordRequestDto;
import com.nimblu.auth.dto.ResetPasswordRequestDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(
            UserService userService,
            AuthService authService) {

        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(
            @Valid @RequestBody RegisterRequestDto request) {

        UserResponseDto response =
                userService.registerUser(request);

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto request) {

        LoginResponseDto response =
                authService.login(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDto> refreshToken(
            @RequestBody RefreshTokenRequestDto request) {

        LoginResponseDto response =
                authService.refreshToken(request);

        return ResponseEntity.ok(response);
    }
    
    
    
    
    

		@PostMapping("/logout")
		public ResponseEntity<Void> logout(
		        @RequestBody RefreshTokenRequestDto request) {
		
		    authService.logout(
		            request != null ? request.getRefreshToken() : null
		    );
		
		    return ResponseEntity.noContent().build();
		}

		
		
		
		
		@PostMapping("/forgot-password")
		public ResponseEntity<String> forgotPassword(
		        @Valid @RequestBody ForgotPasswordRequestDto request) {

		    authService.forgotPassword(request);

		    return ResponseEntity.ok(
		            "If the account exists, a password reset email will be sent."
		    );
		}

		@PostMapping("/reset-password")
		public ResponseEntity<String> resetPassword(
		        @Valid @RequestBody ResetPasswordRequestDto request) {

		    authService.resetPassword(request);

		    return ResponseEntity.ok(
		            "Password reset successfully."
		    );
		}
		
		
		
}
