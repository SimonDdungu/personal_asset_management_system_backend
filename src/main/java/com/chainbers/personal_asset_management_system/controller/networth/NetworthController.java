package com.chainbers.personal_asset_management_system.controller.networth;

import com.chainbers.personal_asset_management_system.dto.metrics.CurrencyTotal;
import com.chainbers.personal_asset_management_system.dto.metrics.PortfolioMonthlyTrends;
import com.chainbers.personal_asset_management_system.dto.networth.NetworthResponse;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.metrics.MetricService;
import com.chainbers.personal_asset_management_system.service.networth.NetworthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/networth")
@RequiredArgsConstructor
public class NetworthController {
    private final NetworthService networthService;
    private final MetricService metricService;

    @GetMapping
    public List<NetworthResponse> getNetworth(@AuthenticationPrincipal User user){
        return networthService.getNetWorth(user.getId());
    }

    @GetMapping("/monthly-trend")
    public List<PortfolioMonthlyTrends> getNetworthMonthlyTrend(@AuthenticationPrincipal User user, @RequestParam int year){
        return metricService.getNetWorthTrend(user.getId(), year);
    }

}
