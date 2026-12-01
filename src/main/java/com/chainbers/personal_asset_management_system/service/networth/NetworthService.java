package com.chainbers.personal_asset_management_system.service.networth;

import com.chainbers.personal_asset_management_system.dto.metrics.CurrencyTotal;
import com.chainbers.personal_asset_management_system.dto.networth.NetworthResponse;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NetworthService {
    private final AssetsRepository assetsRepository;
    private final LiabilityRepository liabilityRepository;

    @Transactional(readOnly = true)
    public List<NetworthResponse> getNetWorth(UUID userId) {

        List<CurrencyTotal> assets = assetsRepository.sumByCurrency(userId);
        List<CurrencyTotal> liabilities = liabilityRepository.sumOutstandingByCurrency(userId);

        Map<Currency, BigDecimal> assetMap = assets.stream()
                .collect(Collectors.toMap(
                        CurrencyTotal::currency,
                        CurrencyTotal::total
                ));

        Map<Currency, BigDecimal> liabilityMap = liabilities.stream()
                .collect(Collectors.toMap(
                        CurrencyTotal::currency,
                        CurrencyTotal::total
                ));

        Set<Currency> currencies = new HashSet<>();
        currencies.addAll(assetMap.keySet());
        currencies.addAll(liabilityMap.keySet());

        return currencies.stream()
                .map(currency -> {
                    BigDecimal totalAssets = assetMap.getOrDefault(currency, BigDecimal.ZERO);
                    BigDecimal totalLiabilities = liabilityMap.getOrDefault(currency, BigDecimal.ZERO);
                    BigDecimal netWorth = totalAssets.subtract(totalLiabilities);

                    return new NetworthResponse(
                            currency,
                            totalAssets,
                            totalLiabilities,
                            netWorth
                    );
                })
                .toList();
    }
}
