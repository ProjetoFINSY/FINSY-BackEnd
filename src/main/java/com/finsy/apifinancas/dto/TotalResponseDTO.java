package com.finsy.apifinancas.dto;

import java.math.BigDecimal;

/** Total de um mês (usado nos cards de receita e despesa). month no formato yyyy-MM. */
public record TotalResponseDTO(String month, BigDecimal total) {
}
