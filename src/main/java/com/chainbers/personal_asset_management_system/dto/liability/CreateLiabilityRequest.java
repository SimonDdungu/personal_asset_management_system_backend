package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;

public record CreateLiabilityRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) String creditor,
        @NotNull LiabilityCategory category,
        @NotNull Currency currency,
        @NotNull @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal originalAmount,
        @NotNull @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal outstandingAmount,
        @NotNull Boolean secured,
        @Digits(integer = 5, fraction = 2) @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal interestRate,
        LocalDate startDate,
        LocalDate maturityDate,
        String description
) {}
