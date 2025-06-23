package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Mixing;

public interface MixingRepository extends JpaRepository<Mixing, Long> {
    // You can add custom query methods here if needed
}
