package com.chainbers.personal_asset_management_system.dto.notification;

import com.chainbers.personal_asset_management_system.entity.notification.NotificationType;

import java.time.Instant;

public record NotificationSearchFilter(
        String title, String relatedEntityId, String relatedEntityType, NotificationType type, Boolean read,
        Instant scheduledAfter, Instant scheduledBefore
) {}
