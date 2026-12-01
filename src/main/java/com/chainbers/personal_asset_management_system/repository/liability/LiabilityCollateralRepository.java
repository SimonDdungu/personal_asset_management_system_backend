package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCollateral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface LiabilityCollateralRepository extends JpaRepository<LiabilityCollateral, UUID>, JpaSpecificationExecutor<LiabilityCollateral> {
    Optional<LiabilityCollateral> findByIdAndLiabilityUserId(UUID id, UUID userId);
}
