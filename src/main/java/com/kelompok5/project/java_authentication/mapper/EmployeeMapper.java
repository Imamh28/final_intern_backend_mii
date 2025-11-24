package com.kelompok5.project.java_authentication.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.kelompok5.project.java_authentication.dto.request.EmployeeCreateRequest;
import com.kelompok5.project.java_authentication.dto.request.EmployeeUpdateRequest;
import com.kelompok5.project.java_authentication.dto.request.RegistrationRequest;
import com.kelompok5.project.java_authentication.dto.response.EmployeeResponse;
import com.kelompok5.project.java_authentication.model.Employee;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EmployeeMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "user", ignore = true)
  Employee toEmployee(RegistrationRequest request);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "user", ignore = true)
  Employee toEmployee(EmployeeCreateRequest request);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "user", ignore = true)
  void updateEmployee(EmployeeUpdateRequest request, @MappingTarget Employee employee);

  EmployeeResponse toEmployeeResponse(Employee employee);

  List<EmployeeResponse> toListEmployeeResponse(List<Employee> employee);
}
