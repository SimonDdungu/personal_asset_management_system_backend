package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.dto.liability.LiabilitySummaryResponse;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCollateral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LiabilityCollateralRepository extends JpaRepository<LiabilityCollateral, UUID>, JpaSpecificationExecutor<LiabilityCollateral> {
    Optional<LiabilityCollateral> findByIdAndLiabilityUserId(UUID id, UUID userId);

    @Query("""
    select c.currency as currency, sum(c.estimatedValue) as total, count(c) as count
    from LiabilityCollateral c
    where c.liability.user.id = :userId
    group by c.currency
    """)
    List<LiabilitySummaryResponse> summarizeCollateralByCurrency(@Param("userId") UUID userId    );

}
