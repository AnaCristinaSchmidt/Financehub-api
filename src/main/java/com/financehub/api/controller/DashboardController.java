package com.financehub.api.controller;

import com.financehub.api.dto.DashboardResponse;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponse monthly(@AuthenticationPrincipal UserPrincipal principal,
                                     @RequestParam(required = false) YearMonth month) {
        return dashboardService.monthly(principal.user(), month == null ? YearMonth.now() : month);
    }
}
