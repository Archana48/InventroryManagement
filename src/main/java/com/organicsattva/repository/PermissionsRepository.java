package com.organicsattva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Permissions;

public interface PermissionsRepository extends JpaRepository<Permissions, Long> {

	
	
	
	
	
	
	  List<Permissions> findByEmail(String email);
	  

}
