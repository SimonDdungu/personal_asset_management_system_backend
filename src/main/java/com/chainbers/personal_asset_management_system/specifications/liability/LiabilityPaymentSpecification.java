package com.chainbers.personal_asset_management_system.specifications.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPayment;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class LiabilityPaymentSpecification {
    public static Specification<LiabilityPayment> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("liability").get("user").get("id"), userId);
    }

    public static Specification<LiabilityPayment> liabilityIs(UUID liabilityId) {
        return (root, query, cb) -> liabilityId == null ? null : cb.equal(root.get("liability").get("id"), liabilityId);
    }

    public static Specification<LiabilityPayment> scheduleIs(UUID scheduleId) {
        return (root, query, cb) -> scheduleId == null ? null : cb.equal(root.get("paymentSchedule").get("id"), scheduleId);
    }

    public static Specification<LiabilityPayment> paymentDateFrom(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.greaterThanOrEqualTo(root.get("paymentDate"), date);
    }

    public static Specification<LiabilityPayment> paymentDateTo(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.lessThanOrEqualTo(root.get("paymentDate"), date);
    }

    public static Specification<LiabilityPayment> amountFrom(BigDecimal amount) {
        return (root, query, cb) -> amount == null ? null : cb.greaterThanOrEqualTo(root.get("amountPaid"), amount);
    }

    public static Specification<LiabilityPayment> amountTo(BigDecimal amount) {
        return (root, query, cb) -> amount == null ? null : cb.lessThanOrEqualTo(root.get("amountPaid"), amount);
    }

    public static Specification<LiabilityPayment> referenceContains(String reference) {
        return (root, query, cb) -> reference == null || reference.isBlank() ? null
                : cb.like(cb.lower(root.get("reference")), "%" + reference.trim().toLowerCase() + "%");
    }
}
