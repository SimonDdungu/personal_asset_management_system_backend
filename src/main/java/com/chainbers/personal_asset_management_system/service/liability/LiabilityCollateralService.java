package com.chainbers.personal_asset_management_system.service.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCollateral;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityCollateralRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityRepository;
import com.chainbers.personal_asset_management_system.specifications.liability.LiabilityCollateralSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LiabilityCollateralService {
    private final LiabilityCollateralRepository collateralRepository;
    private final LiabilityRepository liabilityRepository;

    private LiabilityCollateral findCollateral(UUID id, UUID userId) {
        return collateralRepository.findByIdAndLiabilityUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability collateral not found: " + id));
    }

    private Liability findLiability(UUID id, UUID userId) {
        return liabilityRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability not found: " + id));
    }

    @Transactional(readOnly = true)
    public LiabilityCollateralResponse getById(UUID id, UUID userId) {
        return toResponse(findCollateral(id, userId));
    }

    @Transactional
    public LiabilityCollateralResponse create(CreateLiabilityCollateralRequest request, UUID userId) {
        LiabilityCollateral collateral = new LiabilityCollateral();
        collateral.setLiability(findLiability(request.liabilityId(), userId));
        collateral.setName(request.name());
        collateral.setDescription(request.description());
        collateral.setCurrency(request.currency());
        collateral.setEstimatedValue(request.estimatedValue());
        return toResponse(collateralRepository.save(collateral));
    }

    @Transactional
    public LiabilityCollateralResponse update(UUID id, UpdateLiabilityCollateralRequest request, UUID userId) {
        LiabilityCollateral collateral = findCollateral(id, userId);
        if (request.name() != null && !request.name().isBlank()) collateral.setName(request.name());
        if (request.description() != null) collateral.setDescription(request.description());
        if (request.currency() != null) collateral.setCurrency(request.currency());
        if (request.estimatedValue() != null
                && request.estimatedValue().compareTo(BigDecimal.ZERO) >= 0
                && request.estimatedValue().compareTo(collateral.getEstimatedValue()) != 0) {
            collateral.setEstimatedValue(request.estimatedValue());
        }
        return toResponse(collateral);
    }

    @Transactional(readOnly = true)
    public List<LiabilitySummaryResponse> getCollateralSummary(UUID userId) {
        return collateralRepository.summarizeCollateralByCurrency(userId);
    }

    @Transactional
    public void delete(UUID id, UUID userId) {
        collateralRepository.delete(findCollateral(id, userId));
    }

    @Transactional(readOnly = true)
    public Page<LiabilityCollateralSearchResponse> search(LiabilityCollateralSearchFilter filter, UUID userId, Pageable pageable) {
        Specification<LiabilityCollateral> specification = Specification.allOf(
                LiabilityCollateralSpecification.belongsTo(userId),
                LiabilityCollateralSpecification.liabilityIs(filter.liabilityId()),
                LiabilityCollateralSpecification.nameContains(filter.name()),
                LiabilityCollateralSpecification.currencyIs(filter.currency()),
                LiabilityCollateralSpecification.estimatedValueFrom(filter.minEstimatedValue()),
                LiabilityCollateralSpecification.estimatedValueTo(filter.maxEstimatedValue())
        );
        return collateralRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private LiabilityCollateralResponse toResponse(LiabilityCollateral c) {
        return new LiabilityCollateralResponse(c.getId(), c.getLiability().getId(), c.getName(),
                c.getDescription(), c.getCurrency(), c.getEstimatedValue(), c.getCreatedAt(), c.getUpdatedAt());
    }

    private LiabilityCollateralSearchResponse toSearchResponse(LiabilityCollateral c) {
        return new LiabilityCollateralSearchResponse(c.getId(), c.getLiability().getId(), c.getName(),
                c.getCurrency(), c.getEstimatedValue());
    }
}
