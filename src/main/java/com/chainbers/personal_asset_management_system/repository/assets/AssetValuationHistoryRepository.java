package com.chainbers.personal_asset_management_system.repository.assets;

import com.chainbers.personal_asset_management_system.entity.assets.AssetValuationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface AssetValuationHistoryRepository extends JpaRepository<AssetValuationHistory, UUID>, JpaSpecificationExecutor<AssetValuationHistory> {
    Optional<AssetValuationHistory> findByIdAndAssetsUserId(UUID id, UUID userId);
    void deleteAllByAssetsId(UUID assetId);
}
