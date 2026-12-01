package com.chainbers.personal_asset_management_system.dto.liability;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public record CreateLiabilityCollateralRequest(
        @NotNull UUID liabilityId,
        @NotBlank @Size(max = 255) String name,
        String description,
        @NotNull Currency currency,
        @NotNull @Digits(integer = 17, fraction = 2) @DecimalMin("0.00") BigDecimal estimatedValue
) {}
