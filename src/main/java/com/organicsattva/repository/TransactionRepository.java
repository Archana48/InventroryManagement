package com.organicsattva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.organicsattva.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Add custom queries if needed
	
	
	 @Query("SELECT DISTINCT t.productName FROM Transaction t")
	    List<String> findDistinctProductNames();
	 
	    List<Transaction> findAllByOrderByStatus();
	    List<Transaction> findByStatusOrderByStatus(String status);
}
