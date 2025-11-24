package com.kelompok5.project.java_authentication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryDTO {

  private Long id;

  @NotBlank(message = "Country name is required")
  @Size(min = 2, max = 100, message = "Country name must be between 2 and 100 characters")
  private String name;

  @NotBlank(message = "Country code is required")
  @Pattern(regexp = "^[A-Z]{2,3}$", message = "Country code must be 2-3 uppercase letters")
  private String code;

  @NotNull(message = "Region ID is required")
  private Long regionId;

  private String regionName;
}