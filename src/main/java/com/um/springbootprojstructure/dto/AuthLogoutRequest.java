package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthLogoutRequest {

    @NotBlank
    private String refreshToken;

    public AuthLogoutRequest() {}

    public AuthLogoutRequest(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
}
