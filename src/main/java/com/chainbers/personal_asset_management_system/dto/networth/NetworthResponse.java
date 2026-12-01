package com.chainbers.personal_asset_management_system.dto.networth;

import java.math.BigDecimal;
import java.util.Currency;

public record NetworthResponse(
        Currency currency,
        BigDecimal totalAssets,
        BigDecimal totalLiabilities,
        BigDecimal netWorth
) {
}
