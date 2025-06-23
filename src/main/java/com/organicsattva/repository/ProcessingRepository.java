package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.Processing;

@Repository
public interface ProcessingRepository extends JpaRepository<Processing, Long> {
	


}