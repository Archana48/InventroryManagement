package com.organicsattva.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.organicsattva.entity.Inventory;



public interface InventoryRepository extends JpaRepository<Inventory,Long> {
	
	
	
	 @Query("SELECT DISTINCT i.productName FROM Inventory i")
	    List<String> findDistinctProductNames();

	 @Query("SELECT i FROM Inventory i WHERE i.productName = :productName")
    Inventory findByProductName(@Param("productName") String productName);
	 boolean existsByVendorId(String vendorId);
	 List<Inventory> findByVendorId(String vendorId);
	
	 @Query("SELECT DISTINCT i.totalWeightKg FROM Inventory i WHERE i.vendorId = :vendorId")
	    List<Double> findDistinctTotalWeightKgByVendorId(@Param("vendorId") String vendorId);

	    // Query method to fetch distinct batchCode options based on vendorId
	    @Query("SELECT DISTINCT i.batchsize FROM Inventory i WHERE i.vendorId = :vendorId")
	    List<Integer> findDistinctBatchCodeByVendorId(@Param("vendorId") String vendorId);
	
	
	
}