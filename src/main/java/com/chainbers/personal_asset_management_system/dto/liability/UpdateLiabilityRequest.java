package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;

public record UpdateLiabilityRequest(
        @Size(max = 255) String name,
        @Size(max = 255) String creditor,
        LiabilityCategory category,
        Currency currency,
        @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal originalAmount,
        @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal outstandingAmount,
        Boolean secured,
        @Digits(integer = 5, fraction = 2) @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal interestRate,
        LocalDate startDate,
        LocalDate maturityDate,
        String description
) {}
