package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityFrequency;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreateLiabilityPaymentScheduleRequest(
        @NotNull UUID liabilityId,
        @NotNull @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal instalmentAmount,
        @NotNull LocalDate instalmentDueDate,
        @NotNull LiabilityFrequency frequency,
        @NotNull Boolean active
) {}
