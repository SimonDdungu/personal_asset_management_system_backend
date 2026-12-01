package com.chainbers.personal_asset_management_system.entity.liability;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

@Entity
@Table(name = "liability_valuation_history", indexes = {
@Index(name = "idx_liability_valuation_history_liability_date",
        columnList = "liability_id, recorded_at")
})
@Getter
@Setter
@NoArgsConstructor
public class LiabilityValuationHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liability_id", nullable = false, updatable = false)
    private Liability liability;

    @Column(nullable = false, precision = 19, scale = 2, updatable = false)
    private BigDecimal outstandingAmount;

    @Column(nullable = false, length = 3, updatable = false)
    private Currency currency;

    @CreationTimestamp
    @Column(name = "recorded_at", nullable = false, updatable = false)
    private Instant recordedAt;
}
