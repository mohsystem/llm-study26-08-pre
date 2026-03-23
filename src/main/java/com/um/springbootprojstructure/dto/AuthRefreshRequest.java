package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthRefreshRequest {

    @NotBlank
    private String refreshToken;

    public AuthRefreshRequest() {}

    public AuthRefreshRequest(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
}
