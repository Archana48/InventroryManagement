package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Roasting;

public interface RoastingRepository extends JpaRepository<Roasting, Long> {
    // You can add custom query methods here if needed
}
