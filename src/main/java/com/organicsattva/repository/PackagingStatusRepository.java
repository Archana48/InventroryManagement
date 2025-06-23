package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.PackagingStatus;

@Repository
public interface PackagingStatusRepository extends JpaRepository<PackagingStatus, String> {

	PackagingStatus findByProductName(String productName);
    // You can add custom queries here if needed
}
