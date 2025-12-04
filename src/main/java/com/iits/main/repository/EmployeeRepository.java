package com.iits.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iits.main.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
