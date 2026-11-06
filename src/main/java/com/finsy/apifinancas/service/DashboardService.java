package com.finsy.apifinancas.service;

import com.finsy.apifinancas.domain.User;
import com.finsy.apifinancas.dto.BalanceResponseDTO;
import com.finsy.apifinancas.dto.TotalResponseDTO;
import com.finsy.apifinancas.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public TotalResponseDTO getIncome(User user, String month) {
        YearMonth ym = resolveMonth(month);
        return new TotalResponseDTO(ym.toString(), income(user, ym));
    }

    public TotalResponseDTO getExpense(User user, String month) {
        YearMonth ym = resolveMonth(month);
        return new TotalResponseDTO(ym.toString(), expense(user, ym));
    }

    public BalanceResponseDTO getBalance(User user, String month) {
        YearMonth ym = resolveMonth(month);
        BigDecimal income = income(user, ym);
        BigDecimal expense = expense(user, ym);
        return new BalanceResponseDTO(ym.toString(), income, expense, income.subtract(expense));
    }

    private BigDecimal income(User user, YearMonth ym) {
        return orZero(transactionRepository.sumReceivedByUserAndPeriod(user.getId(), start(ym), end(ym)));
    }

    private BigDecimal expense(User user, YearMonth ym) {
        return orZero(transactionRepository.sumSpentByUserAndPeriod(user.getId(), start(ym), end(ym)));
    }

    /** month nulo/vazio = mês atual. Formato esperado: yyyy-MM. */
    private YearMonth resolveMonth(String month) {
        if (month == null || month.isBlank()) {
            return YearMonth.now();
        }
        try {
            return YearMonth.parse(month);
        } catch (DateTimeParseException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mês inválido. Use o formato yyyy-MM");
        }
    }

    private LocalDate start(YearMonth ym) {
        return ym.atDay(1);
    }

    private LocalDate end(YearMonth ym) {
        return ym.atEndOfMonth();
    }

    private BigDecimal orZero(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}
