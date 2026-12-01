package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.time.YearMonth;

public record LiabilityMonthlyTrend(
        YearMonth month,
        BigDecimal total
) {
}
