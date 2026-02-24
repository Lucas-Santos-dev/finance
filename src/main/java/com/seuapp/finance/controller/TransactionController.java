package com.seuapp.finance.controller;

import com.seuapp.finance.dto.TransactionSummaryDTO;
import com.seuapp.finance.model.Transaction;
import com.seuapp.finance.repository.TransactionRepository;
import com.seuapp.finance.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository repository;

    @Autowired
    TransactionService service;

    @GetMapping("/summary")
    public TransactionSummaryDTO getSummary(){
        return service.getSummary();
    }

    @GetMapping
    public List<Transaction> listAll() {
        return repository.findAll();
    }

    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return repository.save(transaction);
    }
}
