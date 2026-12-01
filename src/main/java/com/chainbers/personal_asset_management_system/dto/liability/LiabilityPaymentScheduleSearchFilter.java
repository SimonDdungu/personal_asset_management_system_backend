package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityFrequency;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record LiabilityPaymentScheduleSearchFilter(
        UUID liabilityId, LiabilityFrequency frequency, Boolean active,
        LocalDate minDueDate, LocalDate maxDueDate,
        BigDecimal minInstalmentAmount, BigDecimal maxInstalmentAmount
) {}
