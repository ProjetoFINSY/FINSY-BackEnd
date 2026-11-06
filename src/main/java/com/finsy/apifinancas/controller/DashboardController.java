package com.finsy.apifinancas.controller;

import com.finsy.apifinancas.domain.User;
import com.finsy.apifinancas.dto.BalanceResponseDTO;
import com.finsy.apifinancas.dto.TotalResponseDTO;
import com.finsy.apifinancas.service.DashboardService;
import com.finsy.apifinancas.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;
    private final UserService userService;

    /** Card 1 — total recebido no mês. month=yyyy-MM */
    @GetMapping("/income")
    public TotalResponseDTO income(@AuthenticationPrincipal OAuth2User principal,
                                   OAuth2AuthenticationToken authentication,
                                   @RequestParam(required = false) String month) {
        User user = userService.getAuthenticatedUser(principal, authentication);
        return dashboardService.getIncome(user, month);
    }

    /** Card 2 — total gasto no mês. */
    @GetMapping("/expense")
    public TotalResponseDTO expense(@AuthenticationPrincipal OAuth2User principal,
                                    OAuth2AuthenticationToken authentication,
                                    @RequestParam(required = false) String month) {
        User user = userService.getAuthenticatedUser(principal, authentication);
        return dashboardService.getExpense(user, month);
    }

    /** Gráfico 3 — receita, despesa e líquido do mês. */
    @GetMapping("/balance")
    public BalanceResponseDTO balance(@AuthenticationPrincipal OAuth2User principal,
                                      OAuth2AuthenticationToken authentication,
                                      @RequestParam(required = false) String month) {
        User user = userService.getAuthenticatedUser(principal, authentication);
        return dashboardService.getBalance(user, month);
    }
}
