package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityFrequency;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateLiabilityPaymentScheduleRequest(
        @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal instalmentAmount,
        LocalDate instalmentDueDate,
        LiabilityFrequency frequency,
        Boolean active
) {}
