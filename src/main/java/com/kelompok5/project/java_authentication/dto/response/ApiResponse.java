package com.kelompok5.project.java_authentication.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

  private String status;
  private String message;
  private T data;
  private LocalDateTime timestamp;
  private Object errors;

  // Success responses
  public static <T> ApiResponse<T> success(T data) {
    return ApiResponse.<T>builder()
        .status("success")
        .message("Operation completed successfully")
        .data(data)
        .timestamp(LocalDateTime.now())
        .build();
  }

  public static <T> ApiResponse<T> success(String message, T data) {
    return ApiResponse.<T>builder()
        .status("success")
        .message(message)
        .data(data)
        .timestamp(LocalDateTime.now())
        .build();
  }

  public static <T> ApiResponse<T> created(T data) {
    return ApiResponse.<T>builder()
        .status("success")
        .message("Resource created successfully")
        .data(data)
        .timestamp(LocalDateTime.now())
        .build();
  }

  public static <T> ApiResponse<T> created(String message, T data) {
    return ApiResponse.<T>builder()
        .status("success")
        .message(message)
        .data(data)
        .timestamp(LocalDateTime.now())
        .build();
  }

  // Error responses
  public static <T> ApiResponse<T> error(String message) {
    return ApiResponse.<T>builder()
        .status("error")
        .message(message)
        .timestamp(LocalDateTime.now())
        .build();
  }

  public static <T> ApiResponse<T> error(String message, Object errors) {
    return ApiResponse.<T>builder()
        .status("error")
        .message(message)
        .errors(errors)
        .timestamp(LocalDateTime.now())
        .build();
  }

  // No content response
  public static <T> ApiResponse<T> noContent(String message) {
    return ApiResponse.<T>builder()
        .status("success")
        .message(message)
        .timestamp(LocalDateTime.now())
        .build();
  }
}