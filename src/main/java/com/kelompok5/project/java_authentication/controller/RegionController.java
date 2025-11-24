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

import com.kelompok5.project.java_authentication.dto.response.ApiResponse;
import com.kelompok5.project.java_authentication.model.Region;
import com.kelompok5.project.java_authentication.service.RegionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/regions")
@RequiredArgsConstructor
@Tag(name = "Region", description = "Region management API")
public class RegionController {
  private final RegionService regionService;

  @GetMapping
  @Operation(summary = "Get all regions", description = "Retrieve a list of all regions")
  public ResponseEntity<ApiResponse<List<Region>>> getAll() {
    return ResponseEntity.ok(ApiResponse.success("Get All Regions successfully", regionService.getAll()));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get region by ID", description = "Retrieve a region")
  public ResponseEntity<ApiResponse<Region>> getByID(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.success("Get Region by ID successfully", regionService.getByID(id)));
  }

  @PostMapping
  @Operation(summary = "Create region", description = "Create a new region")
  public ResponseEntity<ApiResponse<Region>> create(@RequestBody Region region) {
    return new ResponseEntity<>(ApiResponse.created("Region created", regionService.create(region)),
        HttpStatus.CREATED);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update region", description = "Update an existing region")
  public ResponseEntity<ApiResponse<Region>> updateRegion(@PathVariable Long id,
      @Valid @RequestBody Region region) {
    return ResponseEntity.ok(ApiResponse.success("Region updated", regionService.update(id, region)));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete region", description = "Delete a region by ID")
  public ResponseEntity<ApiResponse<Void>> deleteRegion(@PathVariable Long id) {
    regionService.delete(id);
    return ResponseEntity.ok(ApiResponse.noContent("Region deleted"));
  }

}
