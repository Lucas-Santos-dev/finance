package com.seuapp.finance.repository;

import com.seuapp.finance.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Aqui o Spring Data JPA cria automaticamente os métodos
    // save(), findAll(), findById(), deleteById(), etc.
}
