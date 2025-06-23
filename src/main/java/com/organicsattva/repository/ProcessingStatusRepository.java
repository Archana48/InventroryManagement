package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.ProcessingStatus;

@Repository
public interface ProcessingStatusRepository extends JpaRepository<ProcessingStatus, String> {

	ProcessingStatus findByProductName(String productName);
    // You can add custom queries here if needed
}
