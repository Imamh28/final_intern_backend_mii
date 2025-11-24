package com.kelompok5.project.java_authentication.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kelompok5.project.java_authentication.model.Country;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
  List<Country> findByRegionId(Long id);

  Optional<Country> findByCode(String code);

  boolean existsByCode(String code);
}
