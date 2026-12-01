package com.chainbers.personal_asset_management_system.dto.assets;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateAssetValuationHistoryRequest(
        @NotNull UUID assetId,
        @NotNull @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal value
) {}
