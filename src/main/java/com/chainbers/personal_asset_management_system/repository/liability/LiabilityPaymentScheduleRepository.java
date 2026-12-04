package com.chainbers.personal_asset_management_system.repository.liability;

import com.chainbers.personal_asset_management_system.dto.liability.LiabilitySummaryResponse;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LiabilityPaymentScheduleRepository extends JpaRepository<LiabilityPaymentSchedule, UUID>, JpaSpecificationExecutor<LiabilityPaymentSchedule> {
    Optional<LiabilityPaymentSchedule> findByIdAndLiabilityUserId(UUID id, UUID userId);

    @Query("""
    select s from LiabilityPaymentSchedule s
    join fetch s.liability l
    join fetch l.user
    where s.isActive = true
      and s.instalmentDueDate <= :dueDate
    """)
    List<LiabilityPaymentSchedule> findActiveDueSchedules(@Param("dueDate") LocalDate dueDate);

    @Query("""
    select l.currency as currency, sum(p.instalmentAmount) as total, count(p) as count
    from LiabilityPaymentSchedule p
    join p.liability l
    where l.user.id = :userId
      and p.isActive = true
    group by l.currency
    """)
    List<LiabilitySummaryResponse> summarizeScheduledPaymentsByCurrency(@Param("userId") UUID userId);
}
