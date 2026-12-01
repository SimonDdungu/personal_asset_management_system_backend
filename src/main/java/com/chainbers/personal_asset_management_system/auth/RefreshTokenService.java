package com.chainbers.personal_asset_management_system.auth;

import com.chainbers.personal_asset_management_system.entity.tokens.RefreshToken;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.repository.tokens.RefreshTokenRepository;
import com.chainbers.personal_asset_management_system.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    private final UserRepository userRepository;

    private final JwtService jwtService;

    @Value("${app.jwt.refresh-expiration-ms}")
    private long refreshExpirationMs;

    @Value("${app.jwt.refresh-absolute-expiration-ms:0}")
    private long absoluteExpirationMs;

    private final SecureRandom secureRandom = new SecureRandom();

    private String generateRandomToken() {
        byte[] bytes = new byte[64];
        secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    private String hashToken(String token) {
        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    @Transactional
    public TokenResponse createTokens(User user) {

        Instant now = Instant.now();

        String refreshToken = generateRandomToken();

        RefreshToken entity = new RefreshToken();

        entity.setUser(user);
        entity.setTokenHash(hashToken(refreshToken));
        entity.setCreatedAt(now);
        entity.setLastUsedAt(now);
        entity.setExpiresAt(
                now.plusMillis(refreshExpirationMs)
        );

        if (absoluteExpirationMs > 0) {
            entity.setAbsoluteExpiresAt(
                    now.plusMillis(absoluteExpirationMs)
            );
        }

        refreshTokenRepository.save(entity);

        String accessToken =
                jwtService.generateAccessToken(user);

        return new TokenResponse(
                accessToken,
                refreshToken
        );
    }

    @Transactional
    public TokenResponse refresh(String rawToken) {

        RefreshToken oldToken = refreshTokenRepository
                .findByTokenHash(hashToken(rawToken))
                .orElseThrow(() ->
                        new RuntimeException("Invalid refresh token")
                );

        Instant now = Instant.now();

        if (oldToken.getRevokedAt() != null) {
            throw new RuntimeException("Refresh token revoked");
        }

        if (!oldToken.getExpiresAt().isAfter(now)) {
            throw new RuntimeException("Refresh token expired");
        }

        if (oldToken.getAbsoluteExpiresAt() != null &&
                !oldToken.getAbsoluteExpiresAt().isAfter(now)) {
            throw new RuntimeException("Session expired");
        }

        User user = oldToken.getUser();

        // Revoke the previous refresh token.
        oldToken.setRevokedAt(now);
        refreshTokenRepository.save(oldToken);

        // Generate a replacement.
        String newRefreshToken = generateRandomToken();

        RefreshToken replacement = new RefreshToken();

        replacement.setUser(user);
        replacement.setTokenHash(hashToken(newRefreshToken));
        replacement.setCreatedAt(now);
        replacement.setLastUsedAt(now);

        Instant newExpiry = now.plusMillis(refreshExpirationMs);

        if (oldToken.getAbsoluteExpiresAt() != null) {
            newExpiry = newExpiry.isBefore(
                    oldToken.getAbsoluteExpiresAt()
            ) ? newExpiry : oldToken.getAbsoluteExpiresAt();
        }

        replacement.setExpiresAt(newExpiry);
        replacement.setAbsoluteExpiresAt(
                oldToken.getAbsoluteExpiresAt()
        );

        refreshTokenRepository.save(replacement);

        String accessToken =
                jwtService.generateAccessToken(user);

        return new TokenResponse(
                accessToken,
                newRefreshToken
        );
    }
}