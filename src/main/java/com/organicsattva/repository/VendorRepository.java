package com.organicsattva.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.organicsattva.entity.Vendor;



public interface VendorRepository extends JpaRepository<Vendor,Long> {
	Vendor findByEmail(String email);
	boolean existsByVendorId(String vendorId);
	 @Query("SELECT DISTINCT v.prefix FROM Vendor v")
	List<String> findAllPrefixes();
	Vendor findByVendorId(String vendorId);
}