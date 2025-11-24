package com.kelompok5.project.java_authentication.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.kelompok5.project.java_authentication.dto.CountryDTO;
import com.kelompok5.project.java_authentication.model.Country;
import com.kelompok5.project.java_authentication.model.Region;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CountryMapper {

  @Mapping(source = "region.id", target = "regionId")
  @Mapping(source = "region.name", target = "regionName")
  CountryDTO toDTO(Country country);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "region", ignore = true)
  Country toEntity(CountryDTO dto);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "name", source = "dto.name")
  @Mapping(target = "region", source = "region")
  Country toEntityWithRegion(CountryDTO dto, Region region);

  List<CountryDTO> toDTOList(List<Country> countries);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "region", ignore = true)
  void updateEntityFromDTO(CountryDTO dto, @MappingTarget Country country);
}
