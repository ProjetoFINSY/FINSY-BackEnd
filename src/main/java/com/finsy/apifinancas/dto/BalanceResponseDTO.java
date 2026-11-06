package com.finsy.apifinancas.dto;

import java.math.BigDecimal;

/** Receita, despesa e líquido (receita - despesa) de um mês. month no formato yyyy-MM. */
public record BalanceResponseDTO(String month, BigDecimal income, BigDecimal expense, BigDecimal balance) {
}
