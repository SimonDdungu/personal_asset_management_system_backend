package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public record LiabilityValuationHistorySearchFilter(
        UUID liabilityId, Currency currency, BigDecimal minOutstandingAmount, BigDecimal maxOutstandingAmount,
        Instant recordedAfter, Instant recordedBefore
) {}
