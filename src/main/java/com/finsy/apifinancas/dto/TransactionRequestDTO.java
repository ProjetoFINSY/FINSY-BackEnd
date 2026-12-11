package com.finsy.apifinancas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.finsy.apifinancas.domain.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransactionRequestDTO(

    @NotNull(message = "Informe o tipo da transação")
    TransactionType type,

    @NotNull(message = "Informe a data")
    LocalDate date,

    @NotBlank(message = "Informe o item")
    String item,

    String expenseCategory,

    @NotNull(message = "Informe o valor")
    @Positive(message = "O valor deve ser maior que zero")
    BigDecimal amount

) {}
