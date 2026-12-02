package com.chainbers.personal_asset_management_system.specifications.liability;

import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.UUID;

public class LiabilitySpecification {
    public static Specification<Liability> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<Liability> nameContains(String name) {
        return (root, query, cb) -> name == null || name.isBlank() ? null
                : cb.like(cb.lower(root.get("name")), "%" + name.trim().toLowerCase() + "%");
    }

    public static Specification<Liability> creditorContains(String creditor) {
        return (root, query, cb) -> creditor == null || creditor.isBlank() ? null
                : cb.like(cb.lower(root.get("creditor")), "%" + creditor.trim().toLowerCase() + "%");
    }

    public static Specification<Liability> categoryIs(LiabilityCategory category) {
        return (root, query, cb) -> category == null ? null : cb.equal(root.get("category"), category);
    }

    public static Specification<Liability> currencyIs(Currency currency) {
        return (root, query, cb) -> currency == null ? null : cb.equal(root.get("currency"), currency);
    }

    public static Specification<Liability> originalAmountFrom(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.greaterThanOrEqualTo(root.get("originalAmount"), value);
    }

    public static Specification<Liability> originalAmountTo(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.lessThanOrEqualTo(root.get("originalAmount"), value);
    }

    public static Specification<Liability> outstandingAmountFrom(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.greaterThanOrEqualTo(root.get("outstandingAmount"), value);
    }

    public static Specification<Liability> outstandingAmountTo(BigDecimal value) {
        return (root, query, cb) -> value == null ? null : cb.lessThanOrEqualTo(root.get("outstandingAmount"), value);
    }

    public static Specification<Liability> securedIs(Boolean secured) {
        return (root, query, cb) -> secured == null ? null : cb.equal(root.get("isSecured"), secured);
    }

    public static Specification<Liability> interestRateFrom(BigDecimal rate) {
        return (root, query, cb) -> rate == null ? null : cb.greaterThanOrEqualTo(root.get("interestRate"), rate);
    }

    public static Specification<Liability> interestRateTo(BigDecimal rate) {
        return (root, query, cb) -> rate == null ? null : cb.lessThanOrEqualTo(root.get("interestRate"), rate);
    }

    public static Specification<Liability> startDateFrom(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.greaterThanOrEqualTo(root.get("startDate"), date);
    }

    public static Specification<Liability> startDateTo(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.lessThanOrEqualTo(root.get("startDate"), date);
    }

    public static Specification<Liability> maturityDateFrom(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.greaterThanOrEqualTo(root.get("maturityDate"), date);
    }

    public static Specification<Liability> maturityDateTo(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.lessThanOrEqualTo(root.get("maturityDate"), date);
    }
}
