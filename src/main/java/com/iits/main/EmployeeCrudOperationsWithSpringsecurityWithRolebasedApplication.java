package com.iits.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.iits.main.entity.Roles;
import com.iits.main.repository.RoleRepository;

@SpringBootApplication
public class EmployeeCrudOperationsWithSpringsecurityWithRolebasedApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeCrudOperationsWithSpringsecurityWithRolebasedApplication.class, args);
	}
	@Bean
	CommandLineRunner initRoles(RoleRepository roleRepo) {
	    return args -> {
	        if(roleRepo.findByName("USER") == null) roleRepo.save(new Roles(null, "USER"));
	        if(roleRepo.findByName("ADMIN") == null) roleRepo.save(new Roles(null, "ADMIN"));
	    };
	}

}
