package com.chainbers.personal_asset_management_system.specifications.notification;

import com.chainbers.personal_asset_management_system.entity.notification.Notification;
import com.chainbers.personal_asset_management_system.entity.notification.NotificationType;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;
import java.util.UUID;

public class NotificationSpecification {
    public static Specification<Notification> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<Notification> titleContains(String title) {
        return (root, query, cb) -> title == null || title.isBlank() ? null
                : cb.like(cb.lower(root.get("title")), "%" + title.trim().toLowerCase() + "%");
    }

    public static Specification<Notification> relatedEntityIdIs(String entityId) {
        return (root, query, cb) -> entityId == null || entityId.isBlank() ? null
                : cb.equal(root.get("relatedEntityId"), entityId.trim());
    }

    public static Specification<Notification> typeIs(NotificationType type) {
        return (root, query, cb) -> type == null ? null : cb.equal(root.get("type"), type);
    }

    public static Specification<Notification> readIs(Boolean read) {
        return (root, query, cb) -> read == null ? null : cb.equal(root.get("isRead"), read);
    }

    public static Specification<Notification> relatedEntityTypeIs(String entityType) {
        return (root, query, cb) -> entityType == null || entityType.isBlank() ? null
                : cb.equal(cb.lower(root.get("relatedEntityType")), entityType.trim().toLowerCase());
    }

    public static Specification<Notification> scheduledFrom(Instant time) {
        return (root, query, cb) -> time == null ? null : cb.greaterThanOrEqualTo(root.get("scheduledDate"), time);
    }

    public static Specification<Notification> scheduledTo(Instant time) {
        return (root, query, cb) -> time == null ? null : cb.lessThanOrEqualTo(root.get("scheduledDate"), time);
    }
}
