package com.kelompok5.project.java_authentication.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kelompok5.project.java_authentication.exception.ResourceNotFoundException;
import com.kelompok5.project.java_authentication.model.Region;
import com.kelompok5.project.java_authentication.repository.RegionRepository;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegionService {
  private final RegionRepository regionRepo;

  @Transactional(readOnly = true)
  public List<Region> getAll() {
    return regionRepo.findAll();
  }

  @Transactional(readOnly = true)
  public Region getByID(@NonNull Long id) {
    return regionRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Region not found with id: " + id));
  }

  @Transactional
  public Region create(Region region) {
    if (regionRepo.existsByName(region.getName())) {
      throw new IllegalArgumentException("Region with name " + region.getName() + " is aready exists");
    }

    return regionRepo.save(region);
  }

  @Transactional
  public Region update(@NonNull Long id, Region region) {
    Region regionExisting = regionRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Region not found with id" + id));

    regionExisting.setName(region.getName());

    return regionRepo.save(regionExisting);
  }

  @Transactional
  public void delete(@NonNull Long id) {
    if (!regionRepo.existsById(id)) {
      throw new ResourceNotFoundException("Region not found with id" + id);
    }

    regionRepo.deleteById(id);
  }
}
