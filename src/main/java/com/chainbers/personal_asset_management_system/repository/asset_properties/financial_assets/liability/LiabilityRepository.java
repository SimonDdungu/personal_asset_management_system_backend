package com.chainbers.personal_asset_management_system.repository.asset_properties.financial_assets.liability;

import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface LiabilityRepository extends JpaRepository<Liability, UUID>, JpaSpecificationExecutor<Liability> {
    Optional<Liability> findByIdAndUserId(UUID id, UUID userId);
}
