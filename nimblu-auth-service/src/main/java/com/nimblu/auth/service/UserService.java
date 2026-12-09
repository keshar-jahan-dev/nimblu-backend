package com.nimblu.auth.service;

import com.nimblu.auth.dto.RegisterRequestDto;
import com.nimblu.auth.dto.UserResponseDto;


public interface UserService 
{

	UserResponseDto registerUser(RegisterRequestDto request);
	
	UserResponseDto getUserByEmail(String email);
}
