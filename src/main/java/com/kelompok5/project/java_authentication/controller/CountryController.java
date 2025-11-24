package com.kelompok5.project.java_authentication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kelompok5.project.java_authentication.dto.CountryDTO;
import com.kelompok5.project.java_authentication.dto.response.ApiResponse;
import com.kelompok5.project.java_authentication.service.CountryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/countries")
@RequiredArgsConstructor
@Tag(name = "Country", description = "Country management API")
public class CountryController {

  private final CountryService countryService;

  @GetMapping
  @Operation(summary = "Get all countries", description = "Retrieve a list of all countries")
  public ResponseEntity<ApiResponse<List<CountryDTO>>> getAllCountries() {
    List<CountryDTO> countries = countryService.getAll();
    return ResponseEntity.ok(
        ApiResponse.success("Countries retrieved successfully", countries));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get country by ID", description = "Retrieve a specific country by its ID")
  public ResponseEntity<ApiResponse<CountryDTO>> getCountryById(
      @PathVariable Long id) {
    CountryDTO country = countryService.getByID(id);
    return ResponseEntity.ok(
        ApiResponse.success("Country retrieved successfully", country));
  }

  @GetMapping("/region/{regionId}")
  @Operation(summary = "Get countries by region", description = "Retrieve all countries in a specific region")
  public ResponseEntity<ApiResponse<List<CountryDTO>>> getCountriesByRegionId(
      @PathVariable Long regionId) {
    List<CountryDTO> countries = countryService.getCountriesByRegionId(
        regionId);
    return ResponseEntity.ok(
        ApiResponse.success("Countries retrieved successfully", countries));
  }

  @PostMapping
  @Operation(summary = "Create a new country", description = "Create a new country")
  public ResponseEntity<ApiResponse<CountryDTO>> createCountry(
      @Valid @RequestBody CountryDTO countryDTO) {
    CountryDTO createdCountry = countryService.create(countryDTO);
    return new ResponseEntity<>(
        ApiResponse.created("Country created successfully", createdCountry),
        HttpStatus.CREATED);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update country", description = "Update an existing country")
  public ResponseEntity<ApiResponse<CountryDTO>> updateCountry(
      @PathVariable Long id,
      @Valid @RequestBody CountryDTO countryDTO) {
    CountryDTO updatedCountry = countryService.updateCountry(
        id,
        countryDTO);
    return ResponseEntity.ok(
        ApiResponse.success("Country updated successfully", updatedCountry));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete country", description = "Delete a country by its ID")
  public ResponseEntity<ApiResponse<Void>> deleteCountry(
      @PathVariable Long id) {
    countryService.deleteCountry(id);
    return ResponseEntity.ok(
        ApiResponse.noContent("Country deleted successfully"));
  }
}
