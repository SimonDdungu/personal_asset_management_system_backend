package com.chainbers.personal_asset_management_system.controller.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityPaymentScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("liabilities/payment-schedules")
@RequiredArgsConstructor
public class LiabilityPaymentScheduleController {
    private final LiabilityPaymentScheduleService scheduleService;

    @GetMapping("/{id}")
    public LiabilityPaymentScheduleResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return scheduleService.getById(id, user.getId());
    }

    @GetMapping("/total")
    public List<LiabilitySummaryResponse> getTotalScheduledPayments(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return scheduleService.getScheduledPaymentSummary(user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LiabilityPaymentScheduleResponse create(@Valid @RequestBody CreateLiabilityPaymentScheduleRequest request,
                                                   @AuthenticationPrincipal User user) {
        return scheduleService.create(request, user.getId());
    }

    @PatchMapping("/{id}")
    public LiabilityPaymentScheduleResponse update(@PathVariable UUID id,
                                                  @Valid @RequestBody UpdateLiabilityPaymentScheduleRequest request,
                                                  @AuthenticationPrincipal User user) {
        return scheduleService.update(id, request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        scheduleService.delete(id, user.getId());
    }

    @GetMapping
    public Page<LiabilityPaymentScheduleSearchResponse> search(@ModelAttribute LiabilityPaymentScheduleSearchFilter filter,
                                                               @AuthenticationPrincipal User user,
                                                               @PageableDefault(sort = "updatedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return scheduleService.search(filter, user.getId(), pageable);
    }
}
