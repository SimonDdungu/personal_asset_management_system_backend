package com.chainbers.personal_asset_management_system.dto.notification;

import com.chainbers.personal_asset_management_system.entity.notification.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateNotificationRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 255) String message,
        @NotBlank @Size(max = 255) String relatedEntityId,
        @NotBlank @Size(max = 255) String relatedEntityType,
        @NotNull NotificationType type,
        @NotNull Instant scheduledDate
) {}
