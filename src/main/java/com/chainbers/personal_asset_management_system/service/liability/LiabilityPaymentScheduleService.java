package com.chainbers.personal_asset_management_system.service.liability;

import com.chainbers.personal_asset_management_system.dto.liability.*;
import com.chainbers.personal_asset_management_system.entity.liability.Liability;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityPaymentRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityPaymentScheduleRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityRepository;
import com.chainbers.personal_asset_management_system.specifications.liability.LiabilityPaymentScheduleSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LiabilityPaymentScheduleService {
    private final LiabilityPaymentScheduleRepository scheduleRepository;
    private final LiabilityPaymentRepository paymentRepository;
    private final LiabilityRepository liabilityRepository;
    private final LiabilityPaymentScheduleRepository liabilityPaymentScheduleRepository;

    private LiabilityPaymentSchedule findSchedule(UUID id, UUID userId) {
        return scheduleRepository.findByIdAndLiabilityUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability payment schedule not found: " + id));
    }

    private Liability findLiability(UUID id, UUID userId) {
        return liabilityRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Liability not found: " + id));
    }

    private void validateInstalmentAmount(BigDecimal instalmentAmount, Liability liability) {
        if (instalmentAmount.compareTo(liability.getOutstandingAmount()) > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Instalment amount cannot exceed the liability's outstanding balance");
        }
    }

    @Transactional(readOnly = true)
    public LiabilityPaymentScheduleResponse getById(UUID id, UUID userId) {
        return toResponse(findSchedule(id, userId));
    }

    @Transactional
    public LiabilityPaymentScheduleResponse create(CreateLiabilityPaymentScheduleRequest request, UUID userId) {
        Liability liability = findLiability(request.liabilityId(), userId);
        validateInstalmentAmount(request.instalmentAmount(), liability);

        LiabilityPaymentSchedule schedule = new LiabilityPaymentSchedule();
        schedule.setLiability(liability);
        schedule.setInstalmentAmount(request.instalmentAmount());
        schedule.setInstalmentDueDate(request.instalmentDueDate());
        schedule.setFrequency(request.frequency());
        schedule.setActive(request.active());
        return toResponse(scheduleRepository.save(schedule));
    }

    @Transactional
    public LiabilityPaymentScheduleResponse update(UUID id, UpdateLiabilityPaymentScheduleRequest request, UUID userId) {
        LiabilityPaymentSchedule schedule = findSchedule(id, userId);
        if (request.instalmentAmount() != null) {
            validateInstalmentAmount(request.instalmentAmount(), schedule.getLiability());
            schedule.setInstalmentAmount(request.instalmentAmount());
        }
        if (request.instalmentDueDate() != null) schedule.setInstalmentDueDate(request.instalmentDueDate());
        if (request.frequency() != null) schedule.setFrequency(request.frequency());
        if (request.active() != null) schedule.setActive(request.active());
        schedule.setUpdatedAt(Instant.now());
        return toResponse(schedule);
    }

    @Transactional(readOnly = true)
    public List<LiabilitySummaryResponse> getScheduledPaymentSummary(UUID userId) {
        return liabilityPaymentScheduleRepository.summarizeScheduledPaymentsByCurrency(userId);
    }

    @Transactional
    public void delete(UUID id, UUID userId) {
        LiabilityPaymentSchedule schedule = findSchedule(id, userId);
        var payments = paymentRepository.findAllByPaymentScheduleIdAndLiabilityUserId(id, userId);
        payments.forEach(payment -> payment.setPaymentSchedule(null));
        paymentRepository.saveAll(payments);
        scheduleRepository.delete(schedule);
    }

    @Transactional(readOnly = true)
    public Page<LiabilityPaymentScheduleSearchResponse> search(LiabilityPaymentScheduleSearchFilter filter, UUID userId, Pageable pageable) {
        Specification<LiabilityPaymentSchedule> specification = Specification.allOf(
                LiabilityPaymentScheduleSpecification.belongsTo(userId),
                LiabilityPaymentScheduleSpecification.liabilityIs(filter.liabilityId()),
                LiabilityPaymentScheduleSpecification.frequencyIs(filter.frequency()),
                LiabilityPaymentScheduleSpecification.activeIs(filter.active()),
                LiabilityPaymentScheduleSpecification.dueDateFrom(filter.minDueDate()),
                LiabilityPaymentScheduleSpecification.dueDateTo(filter.maxDueDate()),
                LiabilityPaymentScheduleSpecification.amountFrom(filter.minInstalmentAmount()),
                LiabilityPaymentScheduleSpecification.amountTo(filter.maxInstalmentAmount())
        );
        return scheduleRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }

    private LiabilityPaymentScheduleResponse toResponse(LiabilityPaymentSchedule s) {
        return new LiabilityPaymentScheduleResponse(s.getId(), s.getLiability().getId(),
                s.getInstalmentAmount(), s.getInstalmentDueDate(), s.getFrequency(), s.isActive(),
                s.getCreatedAt(), s.getUpdatedAt());
    }

    private LiabilityPaymentScheduleSearchResponse toSearchResponse(LiabilityPaymentSchedule s) {
        return new LiabilityPaymentScheduleSearchResponse(s.getId(), s.getLiability().getId(),
                s.getInstalmentAmount(), s.getInstalmentDueDate(), s.getFrequency(), s.isActive());
    }
}
