
package com.nimblu.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimblu.auth.dto.LoginRequestDto;
import com.nimblu.auth.dto.LoginResponseDto;
import com.nimblu.auth.dto.RegisterRequestDto;
import com.nimblu.auth.dto.UserResponseDto;
import com.nimblu.auth.service.AuthService;
import com.nimblu.auth.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

	    public AuthController(UserService userService,
	            AuthService authService) 
	    {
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
	            @Valid @RequestBody LoginRequestDto request)
	    {

	        LoginResponseDto response =
	                authService.login(request);

	        return ResponseEntity.ok(response);
	    }
}
