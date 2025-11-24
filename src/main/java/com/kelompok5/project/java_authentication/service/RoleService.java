package com.kelompok5.project.java_authentication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kelompok5.project.java_authentication.dto.RoleDTO;
import com.kelompok5.project.java_authentication.exception.ResourceNotFoundException;
import com.kelompok5.project.java_authentication.mapper.RoleMapper;
import com.kelompok5.project.java_authentication.model.Role;
import com.kelompok5.project.java_authentication.repository.RoleRepository;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepo;
    private final RoleMapper roleMapper;

    @Transactional(readOnly = true)
    public List<RoleDTO> getAll() {
        List<Role> roles = roleRepo.findAll();
        return roleMapper.toDtoList(roles);
    }

    @Transactional(readOnly = true)
    public RoleDTO getById(@NonNull Long id) {
        Role role = roleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));

        return roleMapper.toDto(role);
    }

    @Transactional
    public RoleDTO create(RoleDTO roleDTO) {
        if (roleRepo.existsByName(roleDTO.getName())) {
            throw new IllegalArgumentException("Role with name " + roleDTO.getName() + " already exists");
        }

        Role role = roleMapper.toEntity(roleDTO);

        if (role == null) {
            throw new IllegalStateException("Failed to map RoleDTO to Role entity");
        }

        Role savedRole = roleRepo.save(role);

        return roleMapper.toDto(savedRole);
    }

    @Transactional
    public RoleDTO update(RoleDTO roleDTO, @NonNull Long id) {
        Role existingRole = roleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        existingRole.setName(roleDTO.getName());

        Role updatedRole = roleRepo.save(existingRole);
        return roleMapper.toDto(updatedRole);
    }

    @Transactional
    public void delete(@NonNull Long id) {
        if (!roleRepo.existsById(id)) {
            throw new ResourceNotFoundException("Country not found with id: " + id);
        }

        roleRepo.deleteById(id);
    }

    public Role getDefaultUserRole() {

        Optional<Role> existingRole = roleRepo.findByName("USER");

        if (existingRole.isPresent()) {
            return existingRole.get();
        }

        Role newRole = new Role();
        newRole.setName("USER");

        return roleRepo.save(newRole);
    }
}