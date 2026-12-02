package com.chainbers.personal_asset_management_system.controller.assets;

import com.chainbers.personal_asset_management_system.dto.assets.AssetValuationHistoryResponse;
import com.chainbers.personal_asset_management_system.dto.assets.AssetValuationHistorySearchFilter;
import com.chainbers.personal_asset_management_system.dto.assets.AssetValuationHistorySearchResponse;
import com.chainbers.personal_asset_management_system.dto.assets.CreateAssetValuationHistoryRequest;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.assets.AssetValuationHistoryService;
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
@RequestMapping("assets/valuation-history")
@RequiredArgsConstructor
public class AssetValuationHistoryController {
    private final AssetValuationHistoryService assetValuationHistory;

    @GetMapping("/{id}")
    public AssetValuationHistoryResponse getById(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        return assetValuationHistory.getById(id, user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssetValuationHistoryResponse create(@Valid @RequestBody CreateAssetValuationHistoryRequest request,
                                                @AuthenticationPrincipal User user) {
        return assetValuationHistory.create(request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, @AuthenticationPrincipal User user) {
        assetValuationHistory.delete(id, user.getId());
    }

    @GetMapping
    public Page<AssetValuationHistorySearchResponse> search(@ModelAttribute AssetValuationHistorySearchFilter filter,
                                                            @AuthenticationPrincipal User user,
                                                            @PageableDefault(sort = "recordedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return assetValuationHistory.search(filter, user.getId(), pageable);
    }
}
