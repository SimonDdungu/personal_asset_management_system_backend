package com.chainbers.personal_asset_management_system.service.liability;

import com.chainbers.personal_asset_management_system.dto.liability.LiabilityValuationHistoryResponse;
import com.chainbers.personal_asset_management_system.dto.liability.LiabilityValuationHistorySearchFilter;
import com.chainbers.personal_asset_management_system.dto.liability.LiabilityValuationHistorySearchResponse;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityValuationHistory;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityValuationHistoryRepository;
import com.chainbers.personal_asset_management_system.specifications.liability.LiabilityValuationHistorySpecification;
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
public class LiabilityValuationHistoryService {
    private final LiabilityValuationHistoryRepository historyRepository;

    private LiabilityValuationHistory findHistory(UUID id, UUID userId) {
        return historyRepository.findByIdAndLiabilityUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability valuation history not found: " + id));
    }

    @Transactional(readOnly = true)
    public LiabilityValuationHistoryResponse getById(UUID id, UUID userId) {
        return toResponse(findHistory(id, userId));
    }

    @Transactional(readOnly = true)
    public Page<LiabilityValuationHistorySearchResponse> search(
            LiabilityValuationHistorySearchFilter filter, UUID userId, Pageable pageable) {
        Specification<LiabilityValuationHistory> specification = Specification.allOf(
                LiabilityValuationHistorySpecification.belongsTo(userId),
                LiabilityValuationHistorySpecification.liabilityIs(filter.liabilityId()),
                LiabilityValuationHistorySpecification.currencyIs(filter.currency()),
                LiabilityValuationHistorySpecification.amountFrom(filter.minOutstandingAmount()),
                LiabilityValuationHistorySpecification.amountTo(filter.maxOutstandingAmount()),
                LiabilityValuationHistorySpecification.recordedFrom(filter.recordedAfter()),
                LiabilityValuationHistorySpecification.recordedTo(filter.recordedBefore())
        );
        return historyRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private LiabilityValuationHistoryResponse toResponse(LiabilityValuationHistory history) {
        return new LiabilityValuationHistoryResponse(history.getId(), history.getLiability().getId(),
                history.getLiability().getName(), history.getCurrency(),
                history.getOutstandingAmount(), history.getRecordedAt());
    }

    private LiabilityValuationHistorySearchResponse toSearchResponse(LiabilityValuationHistory history) {
        return new LiabilityValuationHistorySearchResponse(history.getId(), history.getLiability().getId(),
                history.getLiability().getName(), history.getCurrency(),
                history.getOutstandingAmount(), history.getRecordedAt());
    }
}
