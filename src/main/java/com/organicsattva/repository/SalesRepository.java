package com.organicsattva.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Sales;

public interface SalesRepository extends JpaRepository<Sales, Long> {
}
