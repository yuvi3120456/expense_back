package com.example.spendsavvy.controller;

import com.example.spendsavvy.model.Transaction;
import com.example.spendsavvy.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping
    public List<Transaction> getTransactionsForUser() {
        // In a real app, you get the user ID from the authenticated principal
        Integer currentUserId = 1; // Placeholder
        return transactionRepository.findByUserId(currentUserId);
    }
    
    @PostMapping
    public Transaction addTransaction(@RequestBody Transaction transaction) {
        // Again, associate with the logged-in user
        Integer currentUserId = 1; // Placeholder
        transaction.setUserId(currentUserId);
        return transactionRepository.save(transaction);
    }

    // Add methods for PUT (update) and DELETE here
}