package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public record LiabilityCollateralResponse(
        UUID id, UUID liabilityId, String name, String description, Currency currency,
        BigDecimal estimatedValue, Instant createdAt, Instant updatedAt
) {}
