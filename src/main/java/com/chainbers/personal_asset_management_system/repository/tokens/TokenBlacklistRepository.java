package com.chainbers.personal_asset_management_system.repository.tokens;

import com.chainbers.personal_asset_management_system.entity.tokens.TokenBlacklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TokenBlacklistRepository extends JpaRepository<TokenBlacklist, UUID> {

    boolean existsByJti(String jti);
}