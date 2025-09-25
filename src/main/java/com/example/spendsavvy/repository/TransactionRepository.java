package com.example.spendsavvy.repository;

import com.example.spendsavvy.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    // Find all transactions for a specific user ID
    List<Transaction> findByUserId(Integer userId);
}