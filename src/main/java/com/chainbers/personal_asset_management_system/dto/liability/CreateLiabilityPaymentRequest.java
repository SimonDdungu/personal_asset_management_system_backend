package com.chainbers.personal_asset_management_system.dto.liability;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreateLiabilityPaymentRequest(
        @NotNull UUID liabilityId,
        UUID paymentScheduleId,
        @NotNull @Digits(integer = 17, fraction = 2) @DecimalMin("0.01") BigDecimal amountPaid,
        @NotNull LocalDate paymentDate,
        @Size(max = 255) String reference
) {}
