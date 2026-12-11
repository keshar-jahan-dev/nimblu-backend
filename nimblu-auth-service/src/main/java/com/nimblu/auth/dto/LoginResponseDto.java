
package com.nimblu.auth.dto;

public class LoginResponseDto {

    private String accessToken;
    private String tokenType;
    private long expiresIn;
    private String refreshToken;

    public LoginResponseDto(
            String accessToken,
            String tokenType,
            long expiresIn,
            String refreshToken) {

        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.refreshToken = refreshToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public String getRefreshToken() {
        return refreshToken;
    }
}
