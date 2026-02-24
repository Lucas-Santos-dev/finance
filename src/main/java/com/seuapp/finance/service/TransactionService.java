package com.seuapp.finance.service;

import com.seuapp.finance.dto.TransactionSummaryDTO;
import com.seuapp.finance.model.Transaction;
import com.seuapp.finance.model.TransactionType;
import com.seuapp.finance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    public TransactionSummaryDTO getSummary(){
        List<Transaction> transactions = repository.findAll();

        BigDecimal income = transactions.stream()
                .filter(t -> t.getType() == TransactionType.RECEITA)
                .map(t -> t.getValue())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal expense = transactions.stream()
                .filter(t -> t.getType() == TransactionType.DESPESA)
                .map(t -> t.getValue())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new TransactionSummaryDTO(income, expense, income.subtract(expense));
    }
}