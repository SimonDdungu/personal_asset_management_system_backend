package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record LiabilityPaymentSearchFilter(
        UUID liabilityId, UUID paymentScheduleId, LocalDate minPaymentDate, LocalDate maxPaymentDate,
        BigDecimal minAmountPaid, BigDecimal maxAmountPaid, String reference
) {}
