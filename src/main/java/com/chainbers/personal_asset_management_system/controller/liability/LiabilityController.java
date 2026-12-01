package com.chainbers.personal_asset_management_system.controller.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("liabilities")
@RequiredArgsConstructor
public class LiabilityController {
    private final LiabilityService liabilityService;

    @GetMapping("/{id}")
    public LiabilityResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return liabilityService.getById(id, user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LiabilityResponse create(@Valid @RequestBody CreateLiabilityRequest request, @AuthenticationPrincipal User user) {
        return liabilityService.create(request, user.getId());
    }

    @PatchMapping("/{id}")
    public LiabilityResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateLiabilityRequest request,
                                    @AuthenticationPrincipal User user) {
        return liabilityService.update(id, request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        liabilityService.delete(id, user.getId());
    }

    @GetMapping
    public Page<LiabilitySearchResponse> search(@ModelAttribute LiabilitySearchFilter filter,
                                                @AuthenticationPrincipal User user, Pageable pageable) {
        return liabilityService.search(filter, user.getId(), pageable);
    }
}
