package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LiabilityPaymentRepository extends JpaRepository<LiabilityPayment, UUID>, JpaSpecificationExecutor<LiabilityPayment> {
    Optional<LiabilityPayment> findByIdAndLiabilityUserId(UUID id, UUID userId);
    List<LiabilityPayment> findAllByPaymentScheduleIdAndLiabilityUserId(UUID paymentScheduleId, UUID userId);
    boolean existsByPaymentScheduleIdAndPaymentDate(UUID paymentScheduleId, LocalDate paymentDate);
}
