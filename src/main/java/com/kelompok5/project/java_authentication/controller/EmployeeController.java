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

import com.kelompok5.project.java_authentication.dto.request.EmployeeCreateRequest;
import com.kelompok5.project.java_authentication.dto.request.EmployeeUpdateRequest;
import com.kelompok5.project.java_authentication.dto.response.ApiResponse;
import com.kelompok5.project.java_authentication.dto.response.EmployeeResponse;
import com.kelompok5.project.java_authentication.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
@Tag(name = "Employee", description = "Employee management API")
public class EmployeeController {
  private final EmployeeService employeeService;

  @GetMapping
  @Operation(summary = "Get all employee", description = "Retrieve a list of all employee")
  public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployee() {
    List<EmployeeResponse> employees = employeeService.getAll();
    return ResponseEntity.ok(
        ApiResponse.success("Employee retrieved successfully", employees));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get employee by ID", description = "Retrieve a specific employee by ID")
  public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeByID(@PathVariable Long id) {
    EmployeeResponse employee = employeeService.getById(id);
    return ResponseEntity.ok(
        ApiResponse.success("Employee retrieved successfully", employee));
  }

  @PostMapping
  @Operation(summary = "Create a new employee", description = "Create a new employee with the provided details")
  public ResponseEntity<ApiResponse<EmployeeResponse>> create(@Validated @RequestBody EmployeeCreateRequest request) {
    EmployeeResponse createdEmployee = employeeService.createEmployee(request);
    return ResponseEntity.status(201).body(
        ApiResponse.created("Employee created successfully", createdEmployee));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update an existing employee", description = "Update the details of an existing employee by ID")
  public ResponseEntity<ApiResponse<EmployeeResponse>> update(@PathVariable Long id,
      @Validated @RequestBody EmployeeUpdateRequest request) {
    EmployeeResponse updatedEmployee = employeeService.updateEmployee(request, id);
    return ResponseEntity.ok(
        ApiResponse.success("Employee updated successfully", updatedEmployee));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete a employee", description = "Delete an existing employee by ID")
  public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
    employeeService.deleteEmployee(id);
    return ResponseEntity.ok(
        ApiResponse.noContent("Employee deleted successfully"));
  }
}