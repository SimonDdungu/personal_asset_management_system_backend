package com.chainbers.personal_asset_management_system.dto.notification;

import com.chainbers.personal_asset_management_system.entity.notification.NotificationType;

import java.time.Instant;
import java.util.UUID;

public record NotificationResponse(
        UUID id, String title, String message, String relatedEntityId, String relatedEntityType,
        NotificationType type, Instant scheduledDate, Instant sentAt, boolean read,
        Instant createdAt, Instant updatedAt
) {}
