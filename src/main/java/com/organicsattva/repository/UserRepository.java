package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
    User findByEmailIgnoreCase(String email);
    Boolean existsByEmail(String email);
}
