package com.kelompok5.project.java_authentication.dto.response;

import java.util.Set;

import com.kelompok5.project.java_authentication.dto.RoleDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
  private Long id;
  private String username;
  private Set<RoleDTO> roles;
  private EmployeeResponse employee;
}