package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public record LiabilityValuationHistorySearchResponse(
        UUID id, UUID liabilityId, String liabilityName, Currency currency,
        BigDecimal outstandingAmount, Instant recordedAt
) {}
