package com.chainbers.personal_asset_management_system.controller.liability;

import com.chainbers.personal_asset_management_system.dto.liability.LiabilityValuationHistoryResponse;
import com.chainbers.personal_asset_management_system.dto.liability.LiabilityValuationHistorySearchFilter;
import com.chainbers.personal_asset_management_system.dto.liability.LiabilityValuationHistorySearchResponse;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityValuationHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("liabilities/valuation-history")
@RequiredArgsConstructor
public class LiabilityValuationHistoryController {
    private final LiabilityValuationHistoryService historyService;

    @GetMapping("/{id}")
    public LiabilityValuationHistoryResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return historyService.getById(id, user.getId());
    }

    @GetMapping
    public Page<LiabilityValuationHistorySearchResponse> search(
            @ModelAttribute LiabilityValuationHistorySearchFilter filter,
            @AuthenticationPrincipal User user,
            @PageableDefault(sort = "recordedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return historyService.search(filter, user.getId(), pageable);
    }
}
