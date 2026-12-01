package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityFrequency;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record LiabilityPaymentScheduleSearchResponse(
        UUID id, UUID liabilityId, BigDecimal instalmentAmount, LocalDate instalmentDueDate,
        LiabilityFrequency frequency, boolean active
) {}
