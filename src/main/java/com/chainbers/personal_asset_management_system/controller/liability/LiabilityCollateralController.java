package com.chainbers.personal_asset_management_system.controller.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityCollateralService;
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
@RequestMapping("liabilities/collateral")
@RequiredArgsConstructor
public class LiabilityCollateralController {
    private final LiabilityCollateralService collateralService;

    @GetMapping("/{id}")
    public LiabilityCollateralResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return collateralService.getById(id, user.getId());
    }

    @GetMapping("/total-estimate")
    public List<LiabilitySummaryResponse> getCollateralSummary(@AuthenticationPrincipal User user) {
        return collateralService.getCollateralSummary(user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LiabilityCollateralResponse create(@Valid @RequestBody CreateLiabilityCollateralRequest request,
                                              @AuthenticationPrincipal User user) {
        return collateralService.create(request, user.getId());
    }

    @PatchMapping("/{id}")
    public LiabilityCollateralResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateLiabilityCollateralRequest request,
                                              @AuthenticationPrincipal User user) {
        return collateralService.update(id, request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        collateralService.delete(id, user.getId());
    }

    @GetMapping
    public Page<LiabilityCollateralSearchResponse> search(@ModelAttribute LiabilityCollateralSearchFilter filter,
                                                          @AuthenticationPrincipal User user,
                                                          @PageableDefault(sort = "updatedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return collateralService.search(filter, user.getId(), pageable);
    }
}
