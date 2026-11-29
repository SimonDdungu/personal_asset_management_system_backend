package com.chainbers.personal_asset_management_system.dto.asset_properties.financial_assets.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateLiabilityRequest(
        @NotBlank(message = "Creditor is required.")
        @Size(max = 255, message = "Creditor exceeds limit.")
        String creditor,

        @NotNull(message = "Liability category is required.")
        LiabilityCategory category,

        @NotBlank(message = "Currency is required.")
        @Size(min = 3, max = 3, message = "Currency must be a 3-character code.")
        String currency,

        @NotNull(message = "Original amount is required.")
        @Digits(integer = 17, fraction = 2, message = "Original amount exceeds limit.")
        @DecimalMin(value = "0.00", message = "Original amount cannot be negative.")
        BigDecimal originalAmount,

        @NotNull(message = "Outstanding amount is required.")
        @Digits(integer = 17, fraction = 2, message = "Outstanding amount exceeds limit.")
        @DecimalMin(value = "0.00", message = "Outstanding amount cannot be negative.")
        BigDecimal outstandingAmount,

        boolean isSecured,
        LocalDate startDate,
        LocalDate maturityDate
) {
}
