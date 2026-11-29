package com.chainbers.personal_asset_management_system.dto.asset_properties.financial_assets.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;

public record LiabilitySearchFilter(
        String creditor,
        LiabilityCategory category,
        Currency currency,
        BigDecimal minOriginalAmount,
        BigDecimal maxOriginalAmount,
        BigDecimal minOutstandingAmount,
        BigDecimal maxOutstandingAmount,
        LocalDate minStartDate,
        LocalDate maxStartDate,
        LocalDate minMaturityDate,
        LocalDate maxMaturityDate,
        Boolean isSecured
) {
}
