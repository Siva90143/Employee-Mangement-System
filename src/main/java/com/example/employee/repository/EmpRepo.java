package com.example.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee.entity.Employees;

public interface EmpRepo extends JpaRepository<Employees, Long> {

	 boolean existsByEmail(String email);
}
