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

import com.kelompok5.project.java_authentication.dto.request.UserCreateRequest;
import com.kelompok5.project.java_authentication.dto.request.UserUpdateRequest;
import com.kelompok5.project.java_authentication.dto.response.ApiResponse;
import com.kelompok5.project.java_authentication.dto.response.UserResponse;
import com.kelompok5.project.java_authentication.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@Tag(name = "User", description = "User management API")
public class UserController {
  private final UserService userService;

  @GetMapping
  @Operation(summary = "Get all user", description = "Retrieve a list of all user")
  public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUser() {
    List<UserResponse> users = userService.getAll();
    return ResponseEntity.ok(
        ApiResponse.success("Users retrieved successfully", users));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get user by ID", description = "Retrieve a specific user by ID")
  public ResponseEntity<ApiResponse<UserResponse>> getUserByID(@PathVariable Long id) {
    UserResponse user = userService.getById(id);
    return ResponseEntity.ok(
        ApiResponse.success("User retrieved successfully", user));
  }

  @PostMapping
  @Operation(summary = "Create a new user", description = "Create a new user with the provided details")
  public ResponseEntity<ApiResponse<UserResponse>> create(@Validated @RequestBody UserCreateRequest request) {
    UserResponse createdUser = userService.createUser(request);
    return ResponseEntity.status(201).body(
        ApiResponse.created("User created successfully", createdUser));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update an existing user", description = "Update the details of an existing user by ID")
  public ResponseEntity<ApiResponse<UserResponse>> update(@PathVariable Long id,
      @Validated @RequestBody UserUpdateRequest request) {
    UserResponse updatedUser = userService.updateUser(request, id);
    return ResponseEntity.ok(
        ApiResponse.success("User updated successfully", updatedUser));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete a user", description = "Delete an existing user by ID")
  public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
    userService.deleteUser(id);
    return ResponseEntity.ok(
        ApiResponse.noContent("User deleted successfully"));
  }
}