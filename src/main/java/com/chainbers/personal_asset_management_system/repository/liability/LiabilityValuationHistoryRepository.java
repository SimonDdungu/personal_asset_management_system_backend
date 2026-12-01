package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityValuationHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LiabilityValuationHistoryRepository extends JpaRepository<LiabilityValuationHistory, UUID> {
}
