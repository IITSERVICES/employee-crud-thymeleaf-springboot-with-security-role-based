package com.iits.main.repository;

 
import org.springframework.data.jpa.repository.JpaRepository;
import com.iits.main.entity.Roles;

public interface RoleRepository extends JpaRepository<Roles, Long> {
    Roles findByName(String name);
}
