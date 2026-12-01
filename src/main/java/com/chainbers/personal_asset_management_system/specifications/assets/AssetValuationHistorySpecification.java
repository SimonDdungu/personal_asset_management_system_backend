package com.chainbers.personal_asset_management_system.specifications.assets;

import com.chainbers.personal_asset_management_system.entity.assets.AssetValuationHistory;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public class AssetValuationHistorySpecification {
    public static Specification<AssetValuationHistory> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("assets").get("user").get("id"), userId);
    }

    public static Specification<AssetValuationHistory> assetIs(UUID assetId) {
        return (root, query, cb) -> assetId == null ? null : cb.equal(root.get("assets").get("id"), assetId);
    }

    public static Specification<AssetValuationHistory> currencyIs(Currency currency) {
        return (root, query, cb) -> currency == null ? null : cb.equal(root.get("currency"), currency);
    }

    public static Specification<AssetValuationHistory> valueFrom(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.greaterThanOrEqualTo(root.get("value"), value);
    }

    public static Specification<AssetValuationHistory> valueTo(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.lessThanOrEqualTo(root.get("value"), value);
    }

    public static Specification<AssetValuationHistory> recordedFrom(Instant time) {
        return (root, query, cb) -> time == null ? null : cb.greaterThanOrEqualTo(root.get("recordedAt"), time);
    }

    public static Specification<AssetValuationHistory> recordedTo(Instant time) {
        return (root, query, cb) -> time == null ? null : cb.lessThanOrEqualTo(root.get("recordedAt"), time);
    }
}
