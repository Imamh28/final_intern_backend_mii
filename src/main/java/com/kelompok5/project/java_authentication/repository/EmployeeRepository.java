package com.kelompok5.project.java_authentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kelompok5.project.java_authentication.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}