package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface LiabilityPaymentScheduleRepository extends JpaRepository<LiabilityPaymentSchedule, UUID>, JpaSpecificationExecutor<LiabilityPaymentSchedule> {
    Optional<LiabilityPaymentSchedule> findByIdAndLiabilityUserId(UUID id, UUID userId);
}
