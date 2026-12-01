package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.util.Currency;

public record LiabilitySummaryResponse(
        Currency currency,
        BigDecimal total,
        Long count
) {
}
