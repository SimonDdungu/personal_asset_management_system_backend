package com.chainbers.personal_asset_management_system.controller.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.dto.metrics.CurrencyTotal;
import com.chainbers.personal_asset_management_system.dto.metrics.PortfolioMonthlyTrends;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityService;
import com.chainbers.personal_asset_management_system.service.metrics.MetricService;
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
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("liabilities")
@RequiredArgsConstructor
public class LiabilityController {
    private final LiabilityService liabilityService;
    private final MetricService metricService;

    @GetMapping("/{id}")
    public LiabilityResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return liabilityService.getById(id, user.getId());
    }

    @GetMapping("/total")
    public List<LiabilitySummaryResponse> getTotalLiabilities(@AuthenticationPrincipal User user) {
        return liabilityService.getLiabilitySummary(user.getId());
    }

    @GetMapping("/monthly-trend")
    public List<PortfolioMonthlyTrends> getTopLiabilities(@AuthenticationPrincipal User user, @RequestParam int year) {
        return metricService.getLiabilityTrend(user.getId(), year);
    }

    @GetMapping("/top-liabilities")
    public Map<String, List<LiabilityLargestResponse>> getTopLiabilities(@AuthenticationPrincipal User user) {
        return liabilityService.getTopLiabilities(user.getId());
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
                                                @AuthenticationPrincipal User user,
                                                @PageableDefault(sort = "updatedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return liabilityService.search(filter, user.getId(), pageable);
    }
}
