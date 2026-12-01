package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public record LiabilityCollateralSearchResponse(
        UUID id, UUID liabilityId, String name, Currency currency, BigDecimal estimatedValue
) {}
