package com.chainbers.personal_asset_management_system.dto.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;

public record LiabilitySearchFilter(
        String name, String creditor, LiabilityCategory category, Currency currency,
        BigDecimal minOriginalAmount, BigDecimal maxOriginalAmount,
        BigDecimal minOutstandingAmount, BigDecimal maxOutstandingAmount, Boolean secured,
        BigDecimal minInterestRate, BigDecimal maxInterestRate,
        LocalDate minStartDate, LocalDate maxStartDate, LocalDate minMaturityDate, LocalDate maxMaturityDate
) {}
