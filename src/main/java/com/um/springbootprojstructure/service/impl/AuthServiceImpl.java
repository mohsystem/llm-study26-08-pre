package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.*;
import com.um.springbootprojstructure.entity.PasswordResetToken;
import com.um.springbootprojstructure.entity.RefreshSession;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.mapper.UserMapper;
import com.um.springbootprojstructure.repository.PasswordResetTokenRepository;
import com.um.springbootprojstructure.repository.RefreshSessionRepository;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.AuthService;
import com.um.springbootprojstructure.service.JwtService;
import com.um.springbootprojstructure.service.PasswordPolicyService;
import com.um.springbootprojstructure.service.TokenHashService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final RefreshSessionRepository refreshSessionRepository;
    private final TokenHashService tokenHashService;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordPolicyService passwordPolicyService;
    private final PasswordEncoder passwordEncoder;
    private final PasswordResetTokenRepository passwordResetTokenRepository;

    public AuthServiceImpl(RefreshSessionRepository refreshSessionRepository,
                           TokenHashService tokenHashService,
                           JwtService jwtService,
                           UserRepository userRepository,
                           PasswordPolicyService passwordPolicyService,
                           PasswordEncoder passwordEncoder,
                           PasswordResetTokenRepository passwordResetTokenRepository) {
        this.refreshSessionRepository = refreshSessionRepository;
        this.tokenHashService = tokenHashService;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordPolicyService = passwordPolicyService;
        this.passwordEncoder = passwordEncoder;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
    }

    @Override
    public AuthTokenResponse login(AuthLoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        String accessToken = jwtService.issueAccessToken(user);
        String refreshToken = jwtService.generateRandomToken();
        String tokenHash = tokenHashService.sha256(refreshToken);

        RefreshSession session = new RefreshSession();
        session.setUser(user);
        session.setTokenHash(tokenHash);
        session.setExpiresAt(Instant.now().plus(jwtService.getRefreshTokenTtl()));
        refreshSessionRepository.save(session);

        return new AuthTokenResponse(accessToken, refreshToken);
    }

    @Override
    public AuthTokenResponse refresh(AuthRefreshRequest request) {
        String tokenHash = tokenHashService.sha256(request.getRefreshToken());
        RefreshSession session = refreshSessionRepository.findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        if (session.isRevoked() || session.getExpiresAt().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Refresh token is revoked or expired");
        }

        String accessToken = jwtService.issueAccessToken(session.getUser());
        return new AuthTokenResponse(accessToken, request.getRefreshToken());
    }

    @Override
    public LogoutResponse logout(AuthLogoutRequest request) {
        String tokenHash = tokenHashService.sha256(request.getRefreshToken());
        RefreshSession session = refreshSessionRepository.findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        session.setRevoked(true);
        refreshSessionRepository.save(session);

        return new LogoutResponse(true, true, "Successfully logged out", Instant.now());
    }

    @Override
    public PasswordRuleCheckResponse<UserProfileResponse> register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return PasswordRuleCheckResponse.rejected(List.of("Email already exists"));
        }

        List<String> errors = passwordPolicyService.validate(request.getPassword(), request.getEmail());
        if (!errors.isEmpty()) {
            return PasswordRuleCheckResponse.rejected(errors);
        }

        User u = new User();
        u.setName(request.getName());
        u.setEmail(request.getEmail());
        u.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        u.setActive(true);
        u.setRoles(Set.of(Role.USER));

        User saved = userRepository.save(u);
        return PasswordRuleCheckResponse.accepted(UserMapper.toProfileResponse(saved));
    }

    @Override
    public PasswordRuleCheckResponse<Void> changePassword(ChangePasswordRequest request) {
        User user = userRepository.findByPublicRef(request.getPublicRef())
                .orElseThrow(() -> new IllegalArgumentException("User not found (publicRef): " + request.getPublicRef()));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            return PasswordRuleCheckResponse.rejected(List.of("Current password is incorrect"));
        }

        List<String> errors = passwordPolicyService.validate(request.getNewPassword(), user.getEmail());
        if (!errors.isEmpty()) {
            return PasswordRuleCheckResponse.rejected(errors);
        }

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        return PasswordRuleCheckResponse.accepted(null);
    }

    @Override
    public PasswordRuleCheckResponse<Void> confirmPasswordReset(ResetPasswordConfirmRequest request) {
        String tokenHash = tokenHashService.sha256(request.getResetToken());

        PasswordResetToken prt = passwordResetTokenRepository.findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("Invalid reset token"));

        if (prt.isUsed()) {
            return PasswordRuleCheckResponse.rejected(List.of("Reset token already used"));
        }
        if (prt.getExpiresAt().isBefore(Instant.now())) {
            return PasswordRuleCheckResponse.rejected(List.of("Reset token expired"));
        }

        User user = prt.getUser();
        List<String> errors = passwordPolicyService.validate(request.getNewPassword(), user.getEmail());
        if (!errors.isEmpty()) {
            return PasswordRuleCheckResponse.rejected(errors);
        }

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        prt.setUsed(true);
        passwordResetTokenRepository.save(prt);

        return PasswordRuleCheckResponse.accepted(null);
    }
}
