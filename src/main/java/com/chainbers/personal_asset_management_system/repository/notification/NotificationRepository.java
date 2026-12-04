package com.chainbers.personal_asset_management_system.repository.notification;

import com.chainbers.personal_asset_management_system.entity.notification.Notification;
import com.chainbers.personal_asset_management_system.entity.notification.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID>, JpaSpecificationExecutor<Notification> {
    Optional<Notification> findByIdAndUserId(UUID id, UUID userId);
    Optional<Notification> findByRelatedEntityIdAndRelatedEntityTypeAndScheduledDateAndType(
            String relatedEntityId, String relatedEntityType, Instant scheduledDate, NotificationType type);
}
