package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.dto.liability.LiabilityLargestResponse;
import com.chainbers.personal_asset_management_system.dto.liability.LiabilitySummaryResponse;
import com.chainbers.personal_asset_management_system.dto.metrics.CurrencyTotal;
import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Currency;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LiabilityRepository extends JpaRepository<Liability, UUID>, JpaSpecificationExecutor<Liability> {
    Optional<Liability> findByIdAndUserId(UUID id, UUID userId);

    @Query("""
    select l.currency as currency, sum(l.outstandingAmount) as total
    from Liability l
    where l.user.id = :userId
    group by l.currency
    """)
    List<CurrencyTotal> sumOutstandingByCurrency(@Param("userId") UUID userId);

    @Query("""
    select new com.yourpackage.LiabilitySummary(
        l.currency,
        sum(l.outstandingAmount),
        count(l)
    )
    from Liability l
    where l.user.id = :userId
    group by l.currency
    """)
    List<LiabilitySummaryResponse> summarizeByCurrency(@Param("userId") UUID userId);

    @Query("""
    select l.name as name, sum(l.outstandingAmount) as total
    from Liability l
    where l.user.id = :userId
      and l.currency = :currency
    group by l.id, l.name
    order by sum(l.outstandingAmount) desc
    limit 4
    """)
    List<LiabilityLargestResponse> getLargestLiabilities(@Param("userId") UUID userId, @Param("currency") Currency currency);
}
