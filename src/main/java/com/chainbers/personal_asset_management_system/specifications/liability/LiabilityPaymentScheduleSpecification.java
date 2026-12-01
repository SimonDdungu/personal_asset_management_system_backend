package com.chainbers.personal_asset_management_system.specifications.liability;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityFrequency;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class LiabilityPaymentScheduleSpecification {
    public static Specification<LiabilityPaymentSchedule> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("liability").get("user").get("id"), userId);
    }

    public static Specification<LiabilityPaymentSchedule> liabilityIs(UUID liabilityId) {
        return (root, query, cb) -> liabilityId == null ? null : cb.equal(root.get("liability").get("id"), liabilityId);
    }

    public static Specification<LiabilityPaymentSchedule> frequencyIs(LiabilityFrequency frequency) {
        return (root, query, cb) -> frequency == null ? null : cb.equal(root.get("frequency"), frequency);
    }

    public static Specification<LiabilityPaymentSchedule> activeIs(Boolean active) {
        return (root, query, cb) -> active == null ? null : cb.equal(root.get("isActive"), active);
    }

    public static Specification<LiabilityPaymentSchedule> dueDateFrom(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.greaterThanOrEqualTo(root.get("instalmentDueDate"), date);
    }

    public static Specification<LiabilityPaymentSchedule> dueDateTo(LocalDate date) {
        return (root, query, cb) -> date == null ? null : cb.lessThanOrEqualTo(root.get("instalmentDueDate"), date);
    }

    public static Specification<LiabilityPaymentSchedule> amountFrom(BigDecimal amount) {
        return (root, query, cb) -> amount == null ? null : cb.greaterThanOrEqualTo(root.get("instalmentAmount"), amount);
    }

    public static Specification<LiabilityPaymentSchedule> amountTo(BigDecimal amount) {
        return (root, query, cb) -> amount == null ? null : cb.lessThanOrEqualTo(root.get("instalmentAmount"), amount);
    }
}
