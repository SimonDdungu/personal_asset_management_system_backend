package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.dto.metrics.CurrencyTotal;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityValuationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LiabilityValuationHistoryRepository extends JpaRepository<LiabilityValuationHistory, UUID>,
        JpaSpecificationExecutor<LiabilityValuationHistory> {
    Optional<LiabilityValuationHistory> findByIdAndLiabilityUserId(UUID id, UUID userId);

    @Query("""
    select l.currency as currency, sum(h.outstandingAmount) as total
    from Liability l
    join LiabilityValuationHistory h on h.liability = l
    where l.user.id = :userId
      and l.createdAt < :monthEnd
      and h.recordedAt = (
          select max(h2.recordedAt)
          from LiabilityValuationHistory h2
          where h2.liability = l
            and h2.recordedAt < :monthEnd
      )
    group by l.currency
    """)
    List<CurrencyTotal> outstandingAtMonthEnd(
            @Param("userId") UUID userId,
            @Param("monthEnd") Instant monthEnd
    );
}
