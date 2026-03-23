package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ResetPasswordConfirmRequest {

    @NotBlank
    private String resetToken;

    @NotBlank
    @Size(min = 1, max = 72)
    private String newPassword;

    public ResetPasswordConfirmRequest() {}

    public String getResetToken() { return resetToken; }
    public void setResetToken(String resetToken) { this.resetToken = resetToken; }

    public String getNewPassword() { return newPassword; }
    public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
}
