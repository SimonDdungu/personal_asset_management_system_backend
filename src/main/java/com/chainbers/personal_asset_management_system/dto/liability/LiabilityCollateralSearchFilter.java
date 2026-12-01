package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public record LiabilityCollateralSearchFilter(
        UUID liabilityId, String name, Currency currency,
        BigDecimal minEstimatedValue, BigDecimal maxEstimatedValue
) {}
