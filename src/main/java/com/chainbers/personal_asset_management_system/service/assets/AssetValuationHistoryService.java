package com.chainbers.personal_asset_management_system.service.assets;

import com.chainbers.personal_asset_management_system.dto.assets.AssetValuationHistoryResponse;
import com.chainbers.personal_asset_management_system.dto.assets.AssetValuationHistorySearchFilter;
import com.chainbers.personal_asset_management_system.dto.assets.AssetValuationHistorySearchResponse;
import com.chainbers.personal_asset_management_system.dto.assets.CreateAssetValuationHistoryRequest;
import com.chainbers.personal_asset_management_system.entity.assets.AssetValuationHistory;
import com.chainbers.personal_asset_management_system.entity.assets.Assets;
import com.chainbers.personal_asset_management_system.repository.assets.AssetValuationHistoryRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetsRepository;
import com.chainbers.personal_asset_management_system.specifications.assets.AssetValuationHistorySpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssetValuationHistoryService {
    private final AssetValuationHistoryRepository historyRepository;
    private final AssetsRepository assetsRepository;

    private AssetValuationHistory findHistory(UUID id, UUID userId) {
        return historyRepository.findByIdAndAssetsUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Asset valuation history not found: " + id));
    }

    @Transactional(readOnly = true)
    public AssetValuationHistoryResponse getById(UUID id, UUID userId) {
        return toResponse(findHistory(id, userId));
    }

    @Transactional
    public AssetValuationHistoryResponse create(CreateAssetValuationHistoryRequest request, UUID userId) {
        Assets asset = assetsRepository.findByIdAndUserIdAndDeletedAtIsNull(request.assetId(), userId)
                .orElseThrow(() -> new EntityNotFoundException("Asset not found: " + request.assetId()));
        asset.setCurrentValue(request.value());
        asset.setCurrentValueUpdatedAt(Instant.now());
        AssetValuationHistory history = new AssetValuationHistory();
        history.setAssets(asset);
        history.setCurrency(asset.getCurrency());
        history.setValue(request.value());
        return toResponse(historyRepository.save(history));
    }

    @Transactional
    public void delete(UUID id, UUID userId) {
        historyRepository.delete(findHistory(id, userId));
    }

    @Transactional(readOnly = true)
    public Page<AssetValuationHistorySearchResponse> search(AssetValuationHistorySearchFilter filter, UUID userId, Pageable pageable) {
        Specification<AssetValuationHistory> specification = Specification.allOf(
                AssetValuationHistorySpecification.belongsTo(userId),
                AssetValuationHistorySpecification.assetIs(filter.assetId()),
                AssetValuationHistorySpecification.currencyIs(filter.currency()),
                AssetValuationHistorySpecification.valueFrom(filter.minValue()),
                AssetValuationHistorySpecification.valueTo(filter.maxValue()),
                AssetValuationHistorySpecification.recordedFrom(filter.recordedAfter()),
                AssetValuationHistorySpecification.recordedTo(filter.recordedBefore())
        );
        return historyRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private AssetValuationHistoryResponse toResponse(AssetValuationHistory h) {
        return new AssetValuationHistoryResponse(h.getId(), h.getAssets().getId(),
                h.getAssets().getName(), h.getCurrency(), h.getValue(), h.getRecordedAt());
    }

    private AssetValuationHistorySearchResponse toSearchResponse(AssetValuationHistory h) {
        return new AssetValuationHistorySearchResponse(h.getId(), h.getAssets().getId(),
                h.getAssets().getName(), h.getCurrency(), h.getValue(), h.getRecordedAt());
    }
}
