
package com.nimblu.auth.service;

import com.nimblu.auth.dto.ForgotPasswordRequestDto;
import com.nimblu.auth.dto.LoginRequestDto;
import com.nimblu.auth.dto.LoginResponseDto;
import com.nimblu.auth.dto.RefreshTokenRequestDto;
import com.nimblu.auth.dto.ResetPasswordRequestDto;

public interface AuthService
{

    LoginResponseDto login(LoginRequestDto request);

    LoginResponseDto refreshToken(RefreshTokenRequestDto request);
    
    
    void logout(String refreshToken);
    
    void forgotPassword(ForgotPasswordRequestDto request);

    void resetPassword(ResetPasswordRequestDto request);
}
