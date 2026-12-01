package com.chainbers.personal_asset_management_system.service.notification;

import com.chainbers.personal_asset_management_system.dto.notification.*;
import com.chainbers.personal_asset_management_system.entity.notification.Notification;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.repository.notification.NotificationRepository;
import com.chainbers.personal_asset_management_system.repository.user.UserRepository;
import com.chainbers.personal_asset_management_system.specifications.notification.NotificationSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    private Notification findNotification(UUID id, UUID userId) {
        return notificationRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found: " + id));
    }

    @Transactional(readOnly = true)
    public NotificationResponse getById(UUID id, UUID userId) {
        return toResponse(findNotification(id, userId));
    }

    @Transactional
    public NotificationResponse create(CreateNotificationRequest request, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + userId));
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setTitle(request.title());
        notification.setMessage(request.message());
        notification.setRelatedEntityId(request.relatedEntityId());
        notification.setRelatedEntityType(request.relatedEntityType());
        notification.setType(request.type());
        notification.setScheduledDate(request.scheduledDate());
        notification.setSentAt(null);
        notification.setRead(false);
        return toResponse(notificationRepository.save(notification));
    }

    @Transactional
    public NotificationResponse update(UUID id, UpdateNotificationRequest request, UUID userId) {
        Notification notification = findNotification(id, userId);
        if (request.title() != null && !request.title().isBlank()) notification.setTitle(request.title());
        if (request.message() != null && !request.message().isBlank()) notification.setMessage(request.message());
        if (request.relatedEntityId() != null && !request.relatedEntityId().isBlank()) notification.setRelatedEntityId(request.relatedEntityId());
        if (request.relatedEntityType() != null && !request.relatedEntityType().isBlank()) notification.setRelatedEntityType(request.relatedEntityType());
        if (request.type() != null) notification.setType(request.type());
        if (request.scheduledDate() != null) notification.setScheduledDate(request.scheduledDate());
        if (request.read() != null) notification.setRead(request.read());
        return toResponse(notification);
    }

    @Transactional
    public void delete(UUID id, UUID userId) {
        notificationRepository.delete(findNotification(id, userId));
    }

    @Transactional(readOnly = true)
    public Page<NotificationSearchResponse> search(NotificationSearchFilter filter, UUID userId, Pageable pageable) {
        Specification<Notification> specification = Specification.allOf(
                NotificationSpecification.belongsTo(userId),
                NotificationSpecification.titleContains(filter.title()),
                NotificationSpecification.relatedEntityIdIs(filter.relatedEntityId()),
                NotificationSpecification.relatedEntityTypeIs(filter.relatedEntityType()),
                NotificationSpecification.typeIs(filter.type()),
                NotificationSpecification.readIs(filter.read()),
                NotificationSpecification.scheduledFrom(filter.scheduledAfter()),
                NotificationSpecification.scheduledTo(filter.scheduledBefore())
        );
        return notificationRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private NotificationResponse toResponse(Notification n) {
        return new NotificationResponse(n.getId(), n.getTitle(), n.getMessage(), n.getRelatedEntityId(),
                n.getRelatedEntityType(), n.getType(), n.getScheduledDate(), n.getSentAt(),
                n.isRead(), n.getCreatedAt(), n.getUpdatedAt());
    }

    private NotificationSearchResponse toSearchResponse(Notification n) {
        return new NotificationSearchResponse(n.getId(), n.getTitle(), n.getMessage(), n.getRelatedEntityId(),
                n.getRelatedEntityType(), n.getType(), n.getScheduledDate(), n.getSentAt(), n.isRead());
    }
}
