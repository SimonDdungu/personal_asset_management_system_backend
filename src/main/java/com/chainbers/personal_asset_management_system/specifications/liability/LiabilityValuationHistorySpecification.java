package com.chainbers.personal_asset_management_system.specifications.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityValuationHistory;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public class LiabilityValuationHistorySpecification {
    public static Specification<LiabilityValuationHistory> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("liability").get("user").get("id"), userId);
    }

    public static Specification<LiabilityValuationHistory> liabilityIs(UUID liabilityId) {
        return (root, query, cb) -> liabilityId == null ? null
                : cb.equal(root.get("liability").get("id"), liabilityId);
    }

    public static Specification<LiabilityValuationHistory> currencyIs(Currency currency) {
        return (root, query, cb) -> currency == null ? null : cb.equal(root.get("currency"), currency);
    }

    public static Specification<LiabilityValuationHistory> amountFrom(BigDecimal amount) {
        return (root, query, cb) -> amount == null ? null
                : cb.greaterThanOrEqualTo(root.get("outstandingAmount"), amount);
    }

    public static Specification<LiabilityValuationHistory> amountTo(BigDecimal amount) {
        return (root, query, cb) -> amount == null ? null
                : cb.lessThanOrEqualTo(root.get("outstandingAmount"), amount);
    }

    public static Specification<LiabilityValuationHistory> recordedFrom(Instant time) {
        return (root, query, cb) -> time == null ? null : cb.greaterThanOrEqualTo(root.get("recordedAt"), time);
    }

    public static Specification<LiabilityValuationHistory> recordedTo(Instant time) {
        return (root, query, cb) -> time == null ? null : cb.lessThanOrEqualTo(root.get("recordedAt"), time);
    }
}
