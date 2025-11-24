package com.kelompok5.project.java_authentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kelompok5.project.java_authentication.model.Region;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {
  boolean existsByName(String name);
}
