package com.chainbers.personal_asset_management_system.dto.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record LiabilityPaymentSearchResponse(
        UUID id, UUID liabilityId, UUID paymentScheduleId, BigDecimal amountPaid,
        LocalDate paymentDate, String reference
) {}
