package com.kelompok5.project.java_authentication.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.kelompok5.project.java_authentication.dto.request.RegistrationRequest;
import com.kelompok5.project.java_authentication.dto.request.UserCreateRequest;
import com.kelompok5.project.java_authentication.dto.request.UserUpdateRequest;
import com.kelompok5.project.java_authentication.dto.response.UserResponse;
import com.kelompok5.project.java_authentication.model.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = { EmployeeMapper.class, RoleMapper.class })
public interface UserMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "roles", ignore = true)
  @Mapping(target = "employee", ignore = true)
  User toUser(RegistrationRequest request);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "employee", ignore = true)
  @Mapping(target = "roles", ignore = true)
  User toUser(UserCreateRequest request);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "employee", ignore = true)
  @Mapping(target = "roles", ignore = true)
  @Mapping(target = "username", ignore = true)
  void updateUser(UserUpdateRequest request, @MappingTarget User user);

  UserResponse toUserResponse(User user);

  List<UserResponse> toListUserResponse(List<User> user);
}
