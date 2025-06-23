package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.MixingStatus;

@Repository
public interface MixingStatusRepository extends JpaRepository<MixingStatus, String> {

	MixingStatus findByProductName(String productName);
    // You can add custom queries here if needed
}
