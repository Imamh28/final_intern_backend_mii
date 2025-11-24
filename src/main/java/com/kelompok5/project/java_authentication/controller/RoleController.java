package com.kelompok5.project.java_authentication.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kelompok5.project.java_authentication.dto.RoleDTO;
import com.kelompok5.project.java_authentication.dto.response.ApiResponse;
import com.kelompok5.project.java_authentication.service.RoleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/roles")
@Tag(name = "Roles", description = "Roles management API")
public class RoleController {
  private final RoleService roleService;

  @GetMapping
  @Operation(summary = "Get all roles", description = "Retrieve a list of all roles")
  public ResponseEntity<ApiResponse<List<RoleDTO>>> getAllRoles() {
    List<RoleDTO> roles = roleService.getAll();
    return ResponseEntity.ok(
        ApiResponse.success("Roles retrieved successfully", roles));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get role by ID", description = "Retrieve a specific role by ID")
  public ResponseEntity<ApiResponse<RoleDTO>> getRoleByID(@PathVariable Long id) {
    RoleDTO role = roleService.getById(id);
    return ResponseEntity.ok(
        ApiResponse.success("Role retrieved successfully", role));
  }

  @PostMapping
  @Operation(summary = "Create a new role", description = "Create a new role with the provided details")
  public ResponseEntity<ApiResponse<RoleDTO>> create(@Validated @RequestBody RoleDTO request) {
    RoleDTO createdRole = roleService.create(request);
    return ResponseEntity.status(201).body(
        ApiResponse.created("Role created successfully", createdRole));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update an existing role", description = "Update the details of an existing role by ID")
  public ResponseEntity<ApiResponse<RoleDTO>> update(@PathVariable Long id, @Validated @RequestBody RoleDTO request) {
    RoleDTO updatedRole = roleService.update(request, id);
    return ResponseEntity.ok(
        ApiResponse.success("Role updated successfully", updatedRole));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete a role", description = "Delete an existing role by ID")
  public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
    roleService.delete(id);
    return ResponseEntity.ok(
        ApiResponse.noContent("Role deleted successfully"));
  }
}