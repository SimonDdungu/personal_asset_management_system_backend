package com.chainbers.personal_asset_management_system.dto.asset_properties.financial_assets.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Currency;
import java.util.UUID;

public record LiabilityResponse(
        UUID id,
        String creditor,
        LiabilityCategory category,
        Currency currency,
        BigDecimal originalAmount,
        BigDecimal outstandingAmount,
        Instant outstandingAmountUpdatedAt,
        boolean isSecured,
        LocalDate startDate,
        LocalDate maturityDate,
        Instant createdAt,
        Instant updatedAt
) {
}
