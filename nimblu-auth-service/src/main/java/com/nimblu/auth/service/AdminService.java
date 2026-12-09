package com.nimblu.auth.service;

import java.util.List;

import com.nimblu.auth.dto.UserResponseDto;

public interface AdminService 
{
	 List<UserResponseDto> getAllUsers();
	 UserResponseDto getUserByCode(String userCode);
	 
	 void deactivateUser(String userCode);

	 void activateUser(String userCode);
}
