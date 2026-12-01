package com.chainbers.personal_asset_management_system.service.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPayment;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityValuationHistory;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityPaymentRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityPaymentScheduleRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityValuationHistoryRepository;
import com.chainbers.personal_asset_management_system.specifications.liability.LiabilityPaymentSpecification;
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
public class LiabilityPaymentService {
    private final LiabilityPaymentRepository paymentRepository;
    private final LiabilityPaymentScheduleRepository scheduleRepository;
    private final LiabilityRepository liabilityRepository;
    private final LiabilityValuationHistoryRepository liabilityValuationHistoryRepository;

    private LiabilityPayment findPayment(UUID id, UUID userId) {
        return paymentRepository.findByIdAndLiabilityUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability payment not found: " + id));
    }

    private Liability findLiability(UUID id, UUID userId) {
        return liabilityRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability not found: " + id));
    }

    @Transactional(readOnly = true)
    public LiabilityPaymentResponse getById(UUID id, UUID userId) {
        return toResponse(findPayment(id, userId));
    }

    @Transactional
    public LiabilityPaymentResponse create(CreateLiabilityPaymentRequest request, UUID userId) {
        Liability liability = findLiability(request.liabilityId(), userId);

        if (request.amountPaid().compareTo(liability.getOutstandingAmount()) > 0) {
            throw new IllegalArgumentException("Payment amount cannot exceed the outstanding balance");
        }

        LiabilityPaymentSchedule schedule = null;
        if (request.paymentScheduleId() != null) {
            schedule = scheduleRepository.findByIdAndLiabilityUserId(request.paymentScheduleId(), userId)
                    .filter(found -> found.getLiability().getId().equals(liability.getId()))
                    .orElseThrow(() -> new EntityNotFoundException("Liability payment schedule not found: " + request.paymentScheduleId()));
        }

        LiabilityPayment payment = new LiabilityPayment();
        payment.setLiability(liability);
        payment.setPaymentSchedule(schedule);
        payment.setAmountPaid(request.amountPaid());
        payment.setPaymentDate(request.paymentDate());
        payment.setReference(request.reference());

        LiabilityPayment savedPayment = paymentRepository.save(payment);

        liability.setOutstandingAmount(liability.getOutstandingAmount().subtract(request.amountPaid()));
        liability.setOutstandingAmountUpdatedAt(Instant.now());

        liabilityRepository.save(liability);

        LiabilityValuationHistory history = new LiabilityValuationHistory();
        history.setLiability(liability);
        history.setOutstandingAmount(liability.getOutstandingAmount());
        history.setCurrency(liability.getCurrency());

        liabilityValuationHistoryRepository.save(history);

        return toResponse(savedPayment);
    }

    @Transactional
    public void delete(UUID id, UUID userId) {
        LiabilityPayment payment = paymentRepository.findByIdAndLiabilityUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability payment not found"));

        Liability liability = payment.getLiability();

        liability.setOutstandingAmount(liability.getOutstandingAmount().add(payment.getAmountPaid()));
        liability.setOutstandingAmountUpdatedAt(Instant.now());

        liabilityRepository.save(liability);

        LiabilityValuationHistory history = new LiabilityValuationHistory();
        history.setLiability(liability);
        history.setOutstandingAmount(liability.getOutstandingAmount());
        history.setCurrency(liability.getCurrency());

        liabilityValuationHistoryRepository.save(history);

        paymentRepository.delete(payment);
    }

    @Transactional(readOnly = true)
    public Page<LiabilityPaymentSearchResponse> search(LiabilityPaymentSearchFilter filter, UUID userId, Pageable pageable) {
        Specification<LiabilityPayment> specification = Specification.allOf(
                LiabilityPaymentSpecification.belongsTo(userId),
                LiabilityPaymentSpecification.liabilityIs(filter.liabilityId()),
                LiabilityPaymentSpecification.scheduleIs(filter.paymentScheduleId()),
                LiabilityPaymentSpecification.paymentDateFrom(filter.minPaymentDate()),
                LiabilityPaymentSpecification.paymentDateTo(filter.maxPaymentDate()),
                LiabilityPaymentSpecification.amountFrom(filter.minAmountPaid()),
                LiabilityPaymentSpecification.amountTo(filter.maxAmountPaid()),
                LiabilityPaymentSpecification.referenceContains(filter.reference())
        );
        return paymentRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private LiabilityPaymentResponse toResponse(LiabilityPayment p) {
        return new LiabilityPaymentResponse(p.getId(), p.getLiability().getId(),
                p.getPaymentSchedule() == null ? null : p.getPaymentSchedule().getId(),
                p.getAmountPaid(), p.getPaymentDate(), p.getReference(), p.getCreatedAt());
    }

    private LiabilityPaymentSearchResponse toSearchResponse(LiabilityPayment p) {
        return new LiabilityPaymentSearchResponse(p.getId(), p.getLiability().getId(),
                p.getPaymentSchedule() == null ? null : p.getPaymentSchedule().getId(),
                p.getAmountPaid(), p.getPaymentDate(), p.getReference());
    }
}
