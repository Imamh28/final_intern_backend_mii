package com.kelompok5.project.java_authentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kelompok5.project.java_authentication.model.Privilege;

public interface PrivilegeRepository extends JpaRepository<Privilege, Long> {
  Privilege findByName(String name);
}