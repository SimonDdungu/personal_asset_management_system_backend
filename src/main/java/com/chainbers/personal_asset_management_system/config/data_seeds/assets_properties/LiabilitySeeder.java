package com.chainbers.personal_asset_management_system.config.data_seeds.assets_properties;

import com.chainbers.personal_asset_management_system.dto.liability.CreateLiabilityRequest;
import com.chainbers.personal_asset_management_system.entity.liability.LiabilityCategory;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.liability.LiabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class LiabilitySeeder {

    private final LiabilityService liabilityService;

    private static final Currency UGX = Currency.getInstance("UGX");

    public void seedLiabilities(User user) {

        List<CreateLiabilityRequest> liabilities = List.of(

                // 1. Residential mortgage
                new CreateLiabilityRequest(
                        "Muyenga Residential Mortgage",
                        "Stanbic Bank Uganda",
                        LiabilityCategory.MORTGAGE,
                        UGX,
                        BigDecimal.valueOf(450_000_000),
                        BigDecimal.valueOf(385_000_000),
                        true,
                        BigDecimal.valueOf(16.50),
                        LocalDate.of(2022, 3, 15),
                        LocalDate.of(2042, 3, 15),
                        "Outstanding mortgage for a residential property in Muyenga, Kampala."
                ),

                // 2. Business expansion loan
                new CreateLiabilityRequest(
                        "Business Expansion Loan",
                        "Centenary Bank",
                        LiabilityCategory.LOAN,
                        UGX,
                        BigDecimal.valueOf(180_000_000),
                        BigDecimal.valueOf(125_000_000),
                        true,
                        BigDecimal.valueOf(18.00),
                        LocalDate.of(2023, 6, 1),
                        LocalDate.of(2028, 6, 1),
                        "Business expansion loan secured against business assets."
                ),

                // 3. Personal loan
                new CreateLiabilityRequest(
                        "Personal Development Loan",
                        "Absa Bank Uganda",
                        LiabilityCategory.LOAN,
                        UGX,
                        BigDecimal.valueOf(50_000_000),
                        BigDecimal.valueOf(32_000_000),
                        false,
                        BigDecimal.valueOf(19.50),
                        LocalDate.of(2024, 1, 10),
                        LocalDate.of(2027, 1, 10),
                        "Unsecured personal loan."
                ),

                // 4. Credit card
                new CreateLiabilityRequest(
                        "Personal Credit Card Balance",
                        "Stanbic Bank Uganda",
                        LiabilityCategory.CREDIT_CARD,
                        UGX,
                        BigDecimal.valueOf(20_000_000),
                        BigDecimal.valueOf(7_500_000),
                        false,
                        BigDecimal.valueOf(24.00),
                        LocalDate.of(2025, 1, 1),
                        null,
                        "Outstanding balance on a personal credit card."
                ),

                // 5. Business overdraft
                new CreateLiabilityRequest(
                        "Business Operating Overdraft",
                        "Bank of Africa Uganda",
                        LiabilityCategory.OVERDRAFT,
                        UGX,
                        BigDecimal.valueOf(40_000_000),
                        BigDecimal.valueOf(18_000_000),
                        true,
                        BigDecimal.valueOf(20.00),
                        LocalDate.of(2025, 2, 1),
                        LocalDate.of(2027, 2, 1),
                        "Business account overdraft facility."
                ),

                // 6. Tax payable
                new CreateLiabilityRequest(
                        "Outstanding Business Tax",
                        "Uganda Revenue Authority",
                        LiabilityCategory.TAX_PAYABLE,
                        UGX,
                        BigDecimal.valueOf(15_000_000),
                        BigDecimal.valueOf(12_000_000),
                        false,
                        BigDecimal.ZERO,
                        LocalDate.of(2025, 7, 1),
                        LocalDate.of(2026, 12, 31),
                        "Outstanding business tax obligation."
                ),

                // 7. Accounts payable
                new CreateLiabilityRequest(
                        "Construction Materials Payable",
                        "Roofings Limited",
                        LiabilityCategory.ACCOUNTS_PAYABLE,
                        UGX,
                        BigDecimal.valueOf(28_000_000),
                        BigDecimal.valueOf(18_500_000),
                        false,
                        BigDecimal.ZERO,
                        LocalDate.of(2026, 8, 1),
                        LocalDate.of(2026, 12, 31),
                        "Outstanding payment for construction materials supplied."
                ),

                // 8. Vehicle loan
                new CreateLiabilityRequest(
                        "Motor Vehicle Financing",
                        "Equity Bank Uganda",
                        LiabilityCategory.LOAN,
                        UGX,
                        BigDecimal.valueOf(120_000_000),
                        BigDecimal.valueOf(76_000_000),
                        true,
                        BigDecimal.valueOf(17.00),
                        LocalDate.of(2024, 5, 20),
                        LocalDate.of(2029, 5, 20),
                        "Vehicle financing secured against the financed vehicle."
                ),

                // 9. Commercial property lease
                new CreateLiabilityRequest(
                        "Commercial Property Lease Obligation",
                        "Property Management Company",
                        LiabilityCategory.LEASE_OBLIGATIONS,
                        UGX,
                        BigDecimal.valueOf(72_000_000),
                        BigDecimal.valueOf(36_000_000),
                        false,
                        BigDecimal.ZERO,
                        LocalDate.of(2025, 1, 1),
                        LocalDate.of(2027, 12, 31),
                        "Remaining contractual rental obligations for commercial premises."
                ),

                // 10. Microfinance loan
                new CreateLiabilityRequest(
                        "Small Business Microfinance Loan",
                        "Pride Microfinance",
                        LiabilityCategory.LOAN,
                        UGX,
                        BigDecimal.valueOf(25_000_000),
                        BigDecimal.valueOf(14_000_000),
                        false,
                        BigDecimal.valueOf(22.00),
                        LocalDate.of(2025, 4, 1),
                        LocalDate.of(2027, 4, 1),
                        "Microfinance loan for small business operations."
                ),

                // 11. Rental property mortgage
                new CreateLiabilityRequest(
                        "Rental Apartments Mortgage",
                        "Housing Finance Bank",
                        LiabilityCategory.MORTGAGE,
                        UGX,
                        BigDecimal.valueOf(320_000_000),
                        BigDecimal.valueOf(275_000_000),
                        true,
                        BigDecimal.valueOf(15.50),
                        LocalDate.of(2023, 9, 1),
                        LocalDate.of(2043, 9, 1),
                        "Mortgage financing for a rental apartment property."
                ),

                // 12. Other liability
                new CreateLiabilityRequest(
                        "Business Working Capital Borrowing",
                        "Private Business Lender",
                        LiabilityCategory.OTHER,
                        UGX,
                        BigDecimal.valueOf(35_000_000),
                        BigDecimal.valueOf(20_000_000),
                        false,
                        BigDecimal.valueOf(12.00),
                        LocalDate.of(2025, 6, 1),
                        LocalDate.of(2027, 6, 1),
                        "Private borrowing for business working capital."
                )
        );

        liabilities.forEach(request -> liabilityService.create(request, user.getId()));
    }
}