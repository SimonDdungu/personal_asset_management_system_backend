package com.chainbers.personal_asset_management_system.service.assets_properties.financial_assets.liability;

import com.chainbers.personal_asset_management_system.dto.asset_properties.financial_assets.liability.*;
import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.repository.asset_properties.financial_assets.liability.LiabilityRepository;
import com.chainbers.personal_asset_management_system.repository.user.UserRepository;
import com.chainbers.personal_asset_management_system.specifications.asset_properties.financial_assets.liability.LiabilitySpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LiabilityService {
    private final LiabilityRepository liabilityRepository;
    private final UserRepository userRepository;

    private Liability findLiability(UUID id, UUID userId) {
        return liabilityRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability not found: " + id));
    }

    @Transactional(readOnly = true)
    public LiabilityResponse getById(UUID id, UUID userId) {
        return toResponse(findLiability(id, userId));
    }

    @Transactional
    public LiabilityResponse create(CreateLiabilityRequest request, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + userId));

        Liability liability = new Liability();
        liability.setUser(user);
        liability.setCreditor(request.creditor());
        liability.setCategory(request.category());
        liability.setCurrency(Currency.getInstance(request.currency()));
        liability.setOriginalAmount(request.originalAmount());
        liability.setOutstandingAmount(request.outstandingAmount());
        liability.setOutstandingAmountUpdatedAt(Instant.now());
        liability.setSecured(request.isSecured());
        liability.setStartDate(request.startDate());
        liability.setMaturityDate(request.maturityDate());
        return toResponse(liabilityRepository.save(liability));
    }

    @Transactional
    public LiabilityResponse update(UUID id, UpdateLiabilityRequest request, UUID userId) {
        Liability liability = findLiability(id, userId);
        if (request.creditor() != null && !request.creditor().isBlank()) liability.setCreditor(request.creditor());
        if (request.category() != null) liability.setCategory(request.category());
        if (request.currency() != null && !request.currency().isBlank()) {
            liability.setCurrency(Currency.getInstance(request.currency()));
        }
        if (request.originalAmount() != null) liability.setOriginalAmount(request.originalAmount());
        if (request.outstandingAmount() != null
                && liability.getOutstandingAmount().compareTo(request.outstandingAmount()) != 0) {
            liability.setOutstandingAmount(request.outstandingAmount());
            liability.setOutstandingAmountUpdatedAt(Instant.now());
        }
        if (request.isSecured() != null) liability.setSecured(request.isSecured());
        if (request.startDate() != null) liability.setStartDate(request.startDate());
        if (request.maturityDate() != null) liability.setMaturityDate(request.maturityDate());
        return toResponse(liability);
    }

    @Transactional(readOnly = true)
    public Page<LiabilitySearchResponse> search(LiabilitySearchFilter filters, UUID userId, Pageable pageable) {
        Specification<Liability> specification = Specification.allOf(
                LiabilitySpecification.belongsTo(userId),
                LiabilitySpecification.nameContainsCreditor(filters.creditor()),
                LiabilitySpecification.categoryIs(filters.category()),
                LiabilitySpecification.currencyIs(filters.currency()),
                LiabilitySpecification.originalAmountFrom(filters.minOriginalAmount()),
                LiabilitySpecification.originalAmountTo(filters.maxOriginalAmount()),
                LiabilitySpecification.outstandingAmountFrom(filters.minOutstandingAmount()),
                LiabilitySpecification.outstandingAmountTo(filters.maxOutstandingAmount()),
                LiabilitySpecification.startDateFrom(filters.minStartDate()),
                LiabilitySpecification.startDateTo(filters.maxStartDate()),
                LiabilitySpecification.maturityDateFrom(filters.minMaturityDate()),
                LiabilitySpecification.maturityDateTo(filters.maxMaturityDate()),
                LiabilitySpecification.securedIs(filters.isSecured())
        );
        return liabilityRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private LiabilityResponse toResponse(Liability liability) {
        return new LiabilityResponse(
                liability.getId(), liability.getCreditor(), liability.getCategory(), liability.getCurrency(),
                liability.getOriginalAmount(), liability.getOutstandingAmount(),
                liability.getOutstandingAmountUpdatedAt(), liability.isSecured(),
                liability.getStartDate(), liability.getMaturityDate(),
                liability.getCreatedAt(), liability.getUpdatedAt()
        );
    }

    private LiabilitySearchResponse toSearchResponse(Liability liability) {
        return new LiabilitySearchResponse(
                liability.getId(), liability.getCreditor(), liability.getCategory(), liability.getCurrency(),
                liability.getOriginalAmount(), liability.getOutstandingAmount(), liability.isSecured(),
                liability.getStartDate(), liability.getMaturityDate()
        );
    }
}
