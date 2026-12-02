package com.chainbers.personal_asset_management_system.controller.notification;

import com.chainbers.personal_asset_management_system.dto.notification.*;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.notification.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping("/{id}")
    public NotificationResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return notificationService.getById(id, user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponse create(@Valid @RequestBody CreateNotificationRequest request,
                                       @AuthenticationPrincipal User user) {
        return notificationService.create(request, user.getId());
    }

    @PatchMapping("/{id}")
    public NotificationResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateNotificationRequest request,
                                       @AuthenticationPrincipal User user) {
        return notificationService.update(id, request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        notificationService.delete(id, user.getId());
    }

    @GetMapping
    public Page<NotificationSearchResponse> search(@ModelAttribute NotificationSearchFilter filter,
                                                   @AuthenticationPrincipal User user,
                                                   @PageableDefault(sort = "updatedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return notificationService.search(filter, user.getId(), pageable);
    }
}
