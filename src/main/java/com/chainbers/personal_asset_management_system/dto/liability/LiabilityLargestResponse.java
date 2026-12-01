package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;

public record LiabilityLargestResponse(
        String name,
        BigDecimal total
) {
}
