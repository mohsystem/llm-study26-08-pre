package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.*;

public interface AuthService {
    AuthTokenResponse login(AuthLoginRequest request);
    AuthTokenResponse refresh(AuthRefreshRequest request);
    LogoutResponse logout(AuthLogoutRequest request);
    PasswordRuleCheckResponse<UserProfileResponse> register(RegisterRequest request);
    PasswordRuleCheckResponse<Void> changePassword(ChangePasswordRequest request);
    PasswordRuleCheckResponse<Void> confirmPasswordReset(ResetPasswordConfirmRequest request);
}
