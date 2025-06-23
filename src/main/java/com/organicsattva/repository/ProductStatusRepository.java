package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.ProductStatus;

@Repository
public interface ProductStatusRepository extends JpaRepository<ProductStatus, String> {

	ProductStatus findByProductName(String productName);
    // You can add custom queries here if needed
}
