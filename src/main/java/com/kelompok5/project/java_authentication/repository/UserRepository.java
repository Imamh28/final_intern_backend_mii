package com.kelompok5.project.java_authentication.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kelompok5.project.java_authentication.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);

  boolean existsByUsername(String username);

  boolean existsByEmployeeEmail(String email);

  boolean existsByEmployeePhone(String phone);

  boolean existsByEmployeeEmailAndIdNot(String email, Long id);
}