package com.kelompok5.project.java_authentication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kelompok5.project.java_authentication.dto.request.RegistrationRequest;
import com.kelompok5.project.java_authentication.dto.request.VerifyOtpRequest;
import com.kelompok5.project.java_authentication.dto.response.ApiResponse;
import com.kelompok5.project.java_authentication.dto.response.UserResponse;
import com.kelompok5.project.java_authentication.service.AuthService;
import com.kelompok5.project.java_authentication.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
@Tag(name = "Auth", description = "Auth management API")
public class AuthController {
  private final UserService userService;
  private final AuthService authService;

  // @PostMapping("/register")
  // @Operation(summary = "Register a new user", description = "Register a new user")
  // public ResponseEntity<ApiResponse<UserResponse>> register(@Validated @RequestBody RegistrationRequest request) {
  //   UserResponse registeredUser = userService.registerUser(request);

  //   return ResponseEntity.status(201).body(ApiResponse.created("Register user successfully", registeredUser));
  // }

  @PostMapping("/register")
  @Operation(summary = "Register a new user", description = "Register a new user")
  public ResponseEntity<String> register(@RequestBody RegistrationRequest request) {
      return ResponseEntity.ok(authService.register(request));
  }

  @PostMapping("/verify-otp")
  @Operation(summary = "Verify OTP", description = "Cerify OTP")
  public ResponseEntity<String> verify(@RequestBody VerifyOtpRequest request) {
      return ResponseEntity.ok(authService.verifyOtp(request));
  }
}