package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityFrequency;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record LiabilityPaymentScheduleResponse(
        UUID id, UUID liabilityId, BigDecimal instalmentAmount, LocalDate instalmentDueDate,
        LiabilityFrequency frequency, boolean active, Instant createdAt, Instant updatedAt
) {}
