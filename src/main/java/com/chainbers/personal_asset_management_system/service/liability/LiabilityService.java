package com.chainbers.personal_asset_management_system.service.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.dto.metrics.CurrencyTotal;
import com.chainbers.personal_asset_management_system.dto.metrics.PortfolioMonthlyTrends;
import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityValuationHistory;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.repository.assets.AssetsRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityValuationHistoryRepository;
import com.chainbers.personal_asset_management_system.repository.user.UserRepository;
import com.chainbers.personal_asset_management_system.specifications.liability.LiabilitySpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.*;

@Service
@RequiredArgsConstructor
public class LiabilityService {
    private final LiabilityRepository liabilityRepository;
    private final LiabilityValuationHistoryRepository liabilityValuationHistoryRepository;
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
        liability.setName(request.name());
        liability.setCreditor(request.creditor());
        liability.setCategory(request.category());
        liability.setCurrency(request.currency());
        liability.setOriginalAmount(request.originalAmount());
        liability.setOutstandingAmount(request.outstandingAmount());
        liability.setOutstandingAmountUpdatedAt(Instant.now());
        liability.setSecured(request.secured());
        liability.setInterestRate(request.interestRate());
        liability.setStartDate(request.startDate());
        liability.setMaturityDate(request.maturityDate());
        liability.setDescription(request.description());

        Liability savedLiability = liabilityRepository.save(liability);

        LiabilityValuationHistory history = new LiabilityValuationHistory();
        history.setLiability(savedLiability);
        history.setOutstandingAmount(savedLiability.getOutstandingAmount());
        history.setCurrency(savedLiability.getCurrency());
        history.setRecordedAt(Instant.now());

        liabilityValuationHistoryRepository.save(history);

        return toResponse(savedLiability);
    }

    @Transactional
    public LiabilityResponse update(UUID id, UpdateLiabilityRequest request, UUID userId) {
        Liability liability = findLiability(id, userId);

        if(request.name() != null && !request.name().isBlank()) liability.setName(request.name());
        if (request.creditor() != null && !request.creditor().isBlank()) liability.setCreditor(request.creditor());
        if (request.category() != null) liability.setCategory(request.category());

        if (request.originalAmount() != null
                && request.originalAmount().compareTo(BigDecimal.ZERO) >= 0
                && request.originalAmount().compareTo(liability.getOriginalAmount()) != 0) {
            liability.setOriginalAmount(request.originalAmount());
        }
        boolean currencyChanged = request.currency() != null && !request.currency().equals(liability.getCurrency());
        if (currencyChanged) {
            liability.setCurrency(request.currency());
        }

        boolean outstandingAmountChanged = request.outstandingAmount() != null && request.outstandingAmount().compareTo(BigDecimal.ZERO) >= 0
                && request.outstandingAmount().compareTo(liability.getOutstandingAmount()) != 0;

        if (outstandingAmountChanged) {
            liability.setOutstandingAmount(request.outstandingAmount());
        }

        if(currencyChanged || outstandingAmountChanged) {
            liability.setOutstandingAmountUpdatedAt(Instant.now());

            LiabilityValuationHistory history = new LiabilityValuationHistory();
            history.setLiability(liability);
            history.setOutstandingAmount(liability.getOutstandingAmount());
            history.setCurrency(liability.getCurrency());
            history.setRecordedAt(Instant.now());
            liabilityValuationHistoryRepository.save(history);
        }

        if (request.secured() != null) liability.setSecured(request.secured());
        if (request.interestRate() != null
                && request.interestRate().compareTo(BigDecimal.ZERO) >= 0
                && request.interestRate().compareTo(new BigDecimal("100.00")) <= 0) {
            liability.setInterestRate(request.interestRate());
        }
        if (request.startDate() != null) liability.setStartDate(request.startDate());
        if (request.maturityDate() != null) liability.setMaturityDate(request.maturityDate());
        if (request.description() != null) liability.setDescription(request.description());
        return toResponse(liability);
    }

    public List<CurrencyTotal> getTotalOutstandingLiabilities(UUID userId) {
        return liabilityRepository.sumOutstandingByCurrency(userId);
    }

    public List<LiabilitySummaryResponse> getLiabilitySummary(UUID userId) {
        return liabilityRepository.summarizeByCurrency(userId);
    }

    @Transactional(readOnly = true)
    public Map<String, List<LiabilityLargestResponse>> getTopLiabilities(UUID userId) {
        Map<String, List<LiabilityLargestResponse>> result = new LinkedHashMap<>();

        for (LiabilitySummaryResponse ct : liabilityRepository.summarizeByCurrency(userId)) {
            List<LiabilityLargestResponse> top = new ArrayList<>(
                    liabilityRepository.getLargestLiabilities(userId, ct.currency())
            );

            BigDecimal topTotal = top.stream()
                    .map(LiabilityLargestResponse::total)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal others = ct.total().subtract(topTotal);

            if (others.compareTo(BigDecimal.ZERO) > 0) {
                top.add(new LiabilityLargestResponse("Others", others));
            }

            result.put(ct.currency().getCurrencyCode(), top);
        }

        return result;
    }

    @Transactional
    public void delete(UUID id, UUID userId) {
        liabilityRepository.delete(findLiability(id, userId));
    }

    @Transactional(readOnly = true)
    public Page<LiabilitySearchResponse> search(LiabilitySearchFilter filter, UUID userId, Pageable pageable) {
        Specification<Liability> specification = Specification.allOf(
                LiabilitySpecification.belongsTo(userId),
                LiabilitySpecification.nameContains(filter.name()),
                LiabilitySpecification.creditorContains(filter.creditor()),
                LiabilitySpecification.categoryIs(filter.category()),
                LiabilitySpecification.currencyIs(filter.currency()),
                LiabilitySpecification.originalAmountFrom(filter.minOriginalAmount()),
                LiabilitySpecification.originalAmountTo(filter.maxOriginalAmount()),
                LiabilitySpecification.outstandingAmountFrom(filter.minOutstandingAmount()),
                LiabilitySpecification.outstandingAmountTo(filter.maxOutstandingAmount()),
                LiabilitySpecification.securedIs(filter.secured()),
                LiabilitySpecification.interestRateFrom(filter.minInterestRate()),
                LiabilitySpecification.interestRateTo(filter.maxInterestRate()),
                LiabilitySpecification.startDateFrom(filter.minStartDate()),
                LiabilitySpecification.startDateTo(filter.maxStartDate()),
                LiabilitySpecification.maturityDateFrom(filter.minMaturityDate()),
                LiabilitySpecification.maturityDateTo(filter.maxMaturityDate())
        );
        return liabilityRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private LiabilityResponse toResponse(Liability l) {
        return new LiabilityResponse(l.getId(), l.getName(), l.getCreditor(), l.getCategory(), l.getCurrency(),
                l.getOriginalAmount(), l.getOutstandingAmount(), l.getOutstandingAmountUpdatedAt(),
                l.isSecured(), l.getInterestRate(), l.getStartDate(), l.getMaturityDate(),
                l.getDescription(), l.getCreatedAt(), l.getUpdatedAt());
    }

    private LiabilitySearchResponse toSearchResponse(Liability l) {
        return new LiabilitySearchResponse(l.getId(), l.getName(), l.getCreditor(), l.getCategory(), l.getCurrency(),
                l.getOriginalAmount(), l.getOutstandingAmount(), l.isSecured(), l.getMaturityDate());
    }
}
