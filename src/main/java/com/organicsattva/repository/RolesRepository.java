package com.organicsattva.repository;

import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Role;
import com.organicsattva.entity.Roles;

public interface RolesRepository extends JpaRepository<Roles, Long> {
    Roles findByRoleName(Role role);
}
