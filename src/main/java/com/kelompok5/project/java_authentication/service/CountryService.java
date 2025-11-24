package com.kelompok5.project.java_authentication.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kelompok5.project.java_authentication.dto.CountryDTO;
import com.kelompok5.project.java_authentication.exception.ResourceNotFoundException;
import com.kelompok5.project.java_authentication.mapper.CountryMapper;
import com.kelompok5.project.java_authentication.model.Country;
import com.kelompok5.project.java_authentication.model.Region;
import com.kelompok5.project.java_authentication.repository.CountryRepository;
import com.kelompok5.project.java_authentication.repository.RegionRepository;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CountryService {
  private final CountryRepository countryRepo;
  private final RegionRepository regionRepo;
  private final CountryMapper countryMapper;

  @Transactional(readOnly = true)
  public List<CountryDTO> getAll() {
    List<Country> countries = countryRepo.findAll();
    return countryMapper.toDTOList(countries);
  }

  @Transactional(readOnly = true)
  public CountryDTO getByID(@NonNull Long id) {
    Country country = countryRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Country not found with id: " + id));
    return countryMapper.toDTO(country);
  }

  @Transactional(readOnly = true)
  public List<CountryDTO> getCountriesByRegionId(@NonNull Long regionId) {
    if (!regionRepo.existsById(regionId)) {
      throw new ResourceNotFoundException("Region not found with id: " + regionId);
    }

    List<Country> countries = countryRepo.findByRegionId(regionId);
    return countryMapper.toDTOList(countries);
  }

  @Transactional
  public CountryDTO create(@NonNull CountryDTO countryDTO) {
    if (countryRepo.existsByCode(countryDTO.getCode())) {
      throw new IllegalArgumentException("Country with code " + countryDTO.getCode() + " already exists");
    }

    Long regionId = countryDTO.getRegionId();

    if (regionId == null) {
      throw new IllegalStateException("Failed to map CountryDTO to Country entity: regionId is null");
    }

    Region region = regionRepo.findById(regionId)
        .orElseThrow(() -> new ResourceNotFoundException("Region not found with id: " + regionId));

    Country country = countryMapper.toEntityWithRegion(countryDTO, region);

    if (country == null) {
      throw new IllegalStateException("Failed to map CountryDTO to Country entity");
    }

    Country savedCountry = countryRepo.save(country);
    return countryMapper.toDTO(savedCountry);
  }

  @Transactional
  public CountryDTO updateCountry(@NonNull Long id, @NonNull CountryDTO countryDTO) {
    Country country = countryRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Country not found with id: " + id));

    Long regionId = countryDTO.getRegionId();

    if (regionId == null) {
      throw new IllegalStateException("Failed to map CountryDTO to Country entity: regionId is null");
    }

    Region region = regionRepo.findById(regionId)
        .orElseThrow(() -> new ResourceNotFoundException("Region not found with id: " + regionId));

    countryMapper.updateEntityFromDTO(countryDTO, country);
    country.setRegion(region);

    Country updatedCountry = countryRepo.save(country);
    return countryMapper.toDTO(updatedCountry);
  }

  @Transactional
  public void deleteCountry(@NonNull Long id) {
    if (!countryRepo.existsById(id)) {
      throw new ResourceNotFoundException("Country not found with id: " + id);
    }
    countryRepo.deleteById(id);
  }
}
