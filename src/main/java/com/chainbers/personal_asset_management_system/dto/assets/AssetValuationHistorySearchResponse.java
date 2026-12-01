package com.chainbers.personal_asset_management_system.dto.assets;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public record AssetValuationHistorySearchResponse(
        UUID id, UUID assetId, String assetName, Currency currency, BigDecimal value, Instant recordedAt
) {}
