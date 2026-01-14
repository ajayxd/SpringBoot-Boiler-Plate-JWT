package com.xclusive.project_ai.auth.service;

import com.xclusive.project_ai.auth.entity.RefreshToken;
import com.xclusive.project_ai.auth.repository.RefreshTokenRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.xclusive.project_ai.auth.dto.LoginRequest;
import com.xclusive.project_ai.auth.entity.User;
import com.xclusive.project_ai.auth.dto.AuthResponse;
import com.xclusive.project_ai.auth.repository.UserRepository;
import com.xclusive.project_ai.auth.repository.UserRoleRepository;
import com.xclusive.project_ai.common_core.tenant.TenantContext;
import com.xclusive.project_ai.security.jwt.JwtUtil;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmailAndActiveTrue(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {

            throw new RuntimeException("Invalid credentials");
        }

        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshTokenValue = jwtUtil.generateRefreshToken();


        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setId(UUID.randomUUID());
        refreshToken.setUser(user);
        refreshToken.setTenantId(user.getTenantId());
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setExpiresAt(Instant.now().plus(30, ChronoUnit.DAYS));

        refreshTokenRepository.save(refreshToken);
        return new AuthResponse(accessToken, refreshTokenValue);
    }

    public AuthResponse refresh(String refreshTokenValue) {

        RefreshToken oldToken = refreshTokenRepository
                .findByTokenAndRevokedFalse(refreshTokenValue)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (oldToken.getExpiresAt().isBefore(Instant.now())) {
            throw new RuntimeException("Refresh token expired");
        }

        oldToken.setRevoked(true);

        User user = oldToken.getUser();

        String newAccessToken = jwtUtil.generateAccessToken(user);
        String newRefreshTokenValue = jwtUtil.generateRefreshToken();

        RefreshToken newToken = new RefreshToken();
        newToken.setId(UUID.randomUUID());
        newToken.setUser(user);
        newToken.setTenantId(user.getTenantId());
        newToken.setToken(newRefreshTokenValue);
        newToken.setExpiresAt(Instant.now().plus(30, ChronoUnit.DAYS));

        refreshTokenRepository.save(newToken);

        return new AuthResponse(newAccessToken, newRefreshTokenValue);
    }

    public void logout(String refreshToken) {
        refreshTokenRepository.findByTokenAndRevokedFalse(refreshToken)
                .ifPresent(rt -> rt.setRevoked(true));
    }

    public void logoutAll(UUID userId) {
        refreshTokenRepository.revokeAllByUser(userId);
    }
}
