package com.example.cashbackengine.repository;

import com.example.cashbackengine.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findTop20ByOrderByCreatedAtDesc();
}

