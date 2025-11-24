package com.kelompok5.project.java_authentication.mapper;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.kelompok5.project.java_authentication.dto.RoleDTO;
import com.kelompok5.project.java_authentication.model.Role;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RoleMapper {

  RoleDTO toDto(Role role);

  List<RoleDTO> toDtoList(List<Role> roles);

  Set<RoleDTO> toDtoSet(Set<Role> roles);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "users", ignore = true)
  @Mapping(target = "privileges", ignore = true)
  Role toEntity(RoleDTO dto);
}
