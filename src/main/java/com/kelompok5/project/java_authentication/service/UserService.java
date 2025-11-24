package com.kelompok5.project.java_authentication.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kelompok5.project.java_authentication.dto.request.RegistrationRequest;
import com.kelompok5.project.java_authentication.dto.request.UserCreateRequest;
import com.kelompok5.project.java_authentication.dto.request.UserUpdateRequest;
import com.kelompok5.project.java_authentication.dto.response.UserResponse;
import com.kelompok5.project.java_authentication.exception.ResourceNotFoundException;
import com.kelompok5.project.java_authentication.mapper.EmployeeMapper;
import com.kelompok5.project.java_authentication.mapper.UserMapper;
import com.kelompok5.project.java_authentication.model.Employee;
import com.kelompok5.project.java_authentication.model.Role;
import com.kelompok5.project.java_authentication.model.User;
import com.kelompok5.project.java_authentication.repository.RoleRepository;
import com.kelompok5.project.java_authentication.repository.UserRepository;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
  private final UserRepository userRepo;
  private final UserMapper userMapper;
  private final EmployeeMapper employeeMapper;
  private final PasswordEncoder passwordEncoder;
  private final RoleService roleService;
  private final RoleRepository roleRepo;

  @Transactional(readOnly = true)
  public List<UserResponse> getAll() {
    List<User> users = userRepo.findAll();
    return userMapper.toListUserResponse(users);
  }

  @Transactional(readOnly = true)
  public UserResponse getById(@NonNull Long id) {
    User user = userRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

    return userMapper.toUserResponse(user);
  }

  @Transactional
  public UserResponse registerUser(RegistrationRequest request) {
    if (userRepo.existsByUsername(request.getUsername())) {
      throw new IllegalArgumentException("Username already exists");
    }

    if (userRepo.existsByEmployeeEmail(request.getEmail())) {
      throw new IllegalArgumentException("Email already exists");
    }

    if (userRepo.existsByEmployeePhone(request.getPhone())) {
      throw new IllegalArgumentException("Phone already exists");
    }

    User user = userMapper.toUser(request);
    user.setPassword(passwordEncoder.encode(request.getPassword()));

    Role defaultRole = roleService.getDefaultUserRole();
    user.getRoles().add(defaultRole);

    Employee employee = employeeMapper.toEmployee(request);
    employee.setUser(user);
    user.setEmployee(employee);

    userRepo.save(user);

    return userMapper.toUserResponse(user);
  }

  @Transactional
  public UserResponse createUser(UserCreateRequest request) {
    if (userRepo.existsByUsername(request.getUsername())) {
      throw new IllegalArgumentException("Username already exists");
    }

    User user = userMapper.toUser(request);
    user.setPassword(passwordEncoder.encode(request.getPassword()));

    Role defaultRole = roleService.getDefaultUserRole();
    user.getRoles().add(defaultRole);

    userRepo.save(user);

    return userMapper.toUserResponse(user);
  }

  @Transactional
  public UserResponse updateUser(UserUpdateRequest request, @NonNull Long id) {
    User user = userRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

    if (request.getPassword() != null && !request.getPassword().isBlank()) {
      user.setPassword(passwordEncoder.encode(request.getPassword()));
    }

    if (request.getRoleIds() != null && !request.getRoleIds().isEmpty()) {
      Set<Role> newRoles = request.getRoleIds().stream()
          .map(roleId -> roleRepo.findById(roleId)
              .orElseThrow(() -> new ResourceNotFoundException("Role not found with id" + roleId)))
          .collect(Collectors.toSet());

      user.setRoles(newRoles);
    }

    userRepo.save(user);

    return userMapper.toUserResponse(user);
  }

  @Transactional
  public void deleteUser(@NonNull Long id) {
    if (!userRepo.existsById(id)) {
      throw new ResourceNotFoundException("Employee not found with id: " + id);
    }
    userRepo.deleteById(id);
  }
}