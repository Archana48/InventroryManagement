package com.organicsattva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.Otp;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {
	
    List<Otp> findByEmail(String email);
}