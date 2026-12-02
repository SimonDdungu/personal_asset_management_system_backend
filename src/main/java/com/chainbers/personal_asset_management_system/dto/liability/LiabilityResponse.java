package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Currency;
import java.util.UUID;

public record LiabilityResponse(
        UUID id, String name, String creditor, LiabilityCategory category, Currency currency,
        BigDecimal originalAmount, BigDecimal outstandingAmount, Instant outstandingAmountUpdatedAt,
        boolean secured, BigDecimal interestRate, LocalDate startDate, LocalDate maturityDate,
        String description, Instant createdAt, Instant updatedAt
) {}
