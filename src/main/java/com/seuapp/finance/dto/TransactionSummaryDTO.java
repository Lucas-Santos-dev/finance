package com.seuapp.finance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TransactionSummaryDTO {
    private BigDecimal totalIncome; //Total de Receitas
    private BigDecimal totalExpense; //Total de Despesas
    private BigDecimal balance; //Saldo Final
}