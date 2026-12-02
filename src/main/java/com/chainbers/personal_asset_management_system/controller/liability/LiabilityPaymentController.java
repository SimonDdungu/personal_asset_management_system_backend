package com.chainbers.personal_asset_management_system.controller.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityPaymentService;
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
@RequestMapping("liabilities/payments")
@RequiredArgsConstructor
public class LiabilityPaymentController {
    private final LiabilityPaymentService paymentService;

    @GetMapping("/{id}")
    public LiabilityPaymentResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return paymentService.getById(id, user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LiabilityPaymentResponse create(@Valid @RequestBody CreateLiabilityPaymentRequest request,
                                           @AuthenticationPrincipal User user) {
        return paymentService.create(request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        paymentService.delete(id, user.getId());
    }

    @GetMapping
    public Page<LiabilityPaymentSearchResponse> search(@ModelAttribute LiabilityPaymentSearchFilter filter,
                                                       @AuthenticationPrincipal User user,
                                                       @PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return paymentService.search(filter, user.getId(), pageable);
    }
}
