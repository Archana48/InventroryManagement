package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Packaging;

public interface PackagingRepository extends JpaRepository<Packaging, Long> {
	
}