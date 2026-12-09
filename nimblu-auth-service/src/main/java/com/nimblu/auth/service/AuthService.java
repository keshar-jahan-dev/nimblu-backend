package com.nimblu.auth.service;

import com.nimblu.auth.dto.LoginRequestDto;
import com.nimblu.auth.dto.LoginResponseDto;

public interface AuthService 
{

    LoginResponseDto login(LoginRequestDto request);

}