package com.chainbers.personal_asset_management_system.dto.notification;

import jakarta.validation.constraints.Size;

import java.time.Instant;

public record UpdateNotificationRequest(
        @Size(max = 255) String title,
        @Size(max = 255) String message,
        @Size(max = 255) String relatedEntityId,
        @Size(max = 255) String relatedEntityType,
        com.chainbers.personal_asset_management_system.entity.notification.NotificationType type,
        Instant scheduledDate,
        Boolean read
) {}
