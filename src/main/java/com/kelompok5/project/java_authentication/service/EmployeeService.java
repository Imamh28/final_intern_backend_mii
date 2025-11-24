package com.kelompok5.project.java_authentication.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kelompok5.project.java_authentication.dto.request.EmployeeCreateRequest;
import com.kelompok5.project.java_authentication.dto.request.EmployeeUpdateRequest;
import com.kelompok5.project.java_authentication.dto.response.EmployeeResponse;
import com.kelompok5.project.java_authentication.exception.ResourceNotFoundException;
import com.kelompok5.project.java_authentication.mapper.EmployeeMapper;
import com.kelompok5.project.java_authentication.model.Employee;
import com.kelompok5.project.java_authentication.model.User;
import com.kelompok5.project.java_authentication.repository.EmployeeRepository;
import com.kelompok5.project.java_authentication.repository.UserRepository;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {
  private final EmployeeRepository employeeRepo;
  private final EmployeeMapper employeeMapper;
  private final UserRepository userRepository;

  @Transactional(readOnly = true)
  public List<EmployeeResponse> getAll() {
    List<Employee> employees = employeeRepo.findAll();
    return employeeMapper.toListEmployeeResponse(employees);
  }

  @Transactional(readOnly = true)
  public EmployeeResponse getById(@NonNull Long id) {
    Employee employee = employeeRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

    return employeeMapper.toEmployeeResponse(employee);
  }

  @Transactional
  public EmployeeResponse createEmployee(EmployeeCreateRequest request) {
    User user = userRepository.findById(request.getUserId())
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    if (user.getEmployee() != null) {
      throw new IllegalArgumentException("User already has an employee");
    }

    if (userRepository.existsByEmployeeEmail(request.getEmail())) {
      throw new IllegalArgumentException("Email already exists");
    }

    Employee emp = employeeMapper.toEmployee(request);
    emp.setUser(user);
    user.setEmployee(emp);

    User savedUser = userRepository.save(user);
    Employee savedEmp = savedUser.getEmployee();

    return employeeMapper.toEmployeeResponse(savedEmp);
  }

  @Transactional
  public EmployeeResponse updateEmployee(EmployeeUpdateRequest request, @NonNull Long id) {
    Employee employee = employeeRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

    if (request.getEmail() != null) {
      if (userRepository.existsByEmployeeEmailAndIdNot(request.getEmail(), id)) {
        throw new IllegalArgumentException("Email already exists");
      }
    }

    employeeMapper.updateEmployee(request, employee);
    employeeRepo.save(employee);

    return employeeMapper.toEmployeeResponse(employee);
  }

  @Transactional
  public void deleteEmployee(@NonNull Long id) {
    if (!employeeRepo.existsById(id)) {
      throw new ResourceNotFoundException("Employee not found with id: " + id);
    }
    employeeRepo.deleteById(id);
  }
}