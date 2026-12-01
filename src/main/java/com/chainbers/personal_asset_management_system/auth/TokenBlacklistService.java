package com.chainbers.personal_asset_management_system.auth;

import com.chainbers.personal_asset_management_system.entity.tokens.TokenBlacklist;
import com.chainbers.personal_asset_management_system.repository.tokens.TokenBlacklistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TokenBlacklistService {

    private final TokenBlacklistRepository blacklistRepository;

    public boolean isBlacklisted(String jti) {
        return blacklistRepository.existsByJti(jti);
    }

    @Transactional
    public void blacklist(String jti, Instant expiresAt) {

        if (blacklistRepository.existsByJti(jti)) {
            return;
        }

        TokenBlacklist token = new TokenBlacklist();

        token.setJti(jti);
        token.setExpiresAt(expiresAt);
        token.setCreatedAt(Instant.now());

        blacklistRepository.save(token);
    }
}