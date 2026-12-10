package com.finsy.apifinancas.dto;

import com.finsy.apifinancas.domain.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ReceiptSuggestionDTO(
        boolean receipt,
        TransactionType type,
        LocalDate date,
        String item,
        String expenseCategory,
        BigDecimal amount,
        List<Item> items) {

    public record Item(String description, BigDecimal amount, String category) {}
}