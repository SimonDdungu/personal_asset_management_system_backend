package com.chainbers.personal_asset_management_system.specifications.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCollateral;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public class LiabilityCollateralSpecification {
    public static Specification<LiabilityCollateral> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("liability").get("user").get("id"), userId);
    }

    public static Specification<LiabilityCollateral> liabilityIs(UUID liabilityId) {
        return (root, query, cb) -> liabilityId == null ? null : cb.equal(root.get("liability").get("id"), liabilityId);
    }

    public static Specification<LiabilityCollateral> nameContains(String name) {
        return (root, query, cb) -> name == null || name.isBlank() ? null
                : cb.like(cb.lower(root.get("name")), "%" + name.trim().toLowerCase() + "%");
    }

    public static Specification<LiabilityCollateral> currencyIs(Currency currency) {
        return (root, query, cb) -> currency == null ? null : cb.equal(root.get("currency"), currency);
    }

    public static Specification<LiabilityCollateral> estimatedValueFrom(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.greaterThanOrEqualTo(root.get("estimatedValue"), value);
    }

    public static Specification<LiabilityCollateral> estimatedValueTo(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.lessThanOrEqualTo(root.get("estimatedValue"), value);
    }
}
