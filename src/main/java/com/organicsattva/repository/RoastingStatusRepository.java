package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.RoastingStatus;

@Repository
public interface RoastingStatusRepository extends JpaRepository<RoastingStatus, String> {

	RoastingStatus findByProductName(String productName);
    // You can add custom queries here if needed
}
