package com.organicsattva.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.Transaction;
import com.organicsattva.repository.TransactionRepository;

@RestController
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
@RequestMapping("api/v1/auth/api/transactions") 
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping
    List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
    @GetMapping("/productNames")
    public List<String> getProductNamesFromTransaction() {
        List<String> productNames = transactionRepository.findDistinctProductNames();
        return productNames;
    }

    @GetMapping("/sales-transactions")
    public List<Transaction> getSalesTransactions() {
        // Fetch and return only "SALES" transactions
        return transactionRepository.findByStatusOrderByStatus("SALES");
    }

    @GetMapping("/purchased-transactions")
    public List<Transaction> getPurchasedTransactions() {
        // Fetch and return only "PURCHASED" transactions
        return transactionRepository.findByStatusOrderByStatus("PURCHASED");
    }

   
}
