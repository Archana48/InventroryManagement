package com.organicsattva;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import com.organicsattva.entity.Role;
import com.organicsattva.entity.Roles;
import com.organicsattva.repository.RolesRepository;

@SpringBootApplication
public class OrganicsattvaApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrganicsattvaApplication.class, args);
	}

	private final RolesRepository rolesRepository;

	public OrganicsattvaApplication(RolesRepository rolesRepository) {
		this.rolesRepository = rolesRepository;
	}


	@EventListener(ApplicationReadyEvent.class)
	public void initializeRoles() {
		if(rolesRepository.findByRoleName(Role.USER)==null)
			rolesRepository.save(new Roles(Role.USER));
		if(rolesRepository.findByRoleName(Role.ADMIN)==null)
			rolesRepository.save(new Roles(Role.ADMIN));

	}

}
