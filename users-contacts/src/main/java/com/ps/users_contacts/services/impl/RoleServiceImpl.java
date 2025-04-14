package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.RoleDto;
import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.repositories.RoleRepository;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;

    public RoleServiceImpl(RoleRepository roleRepository, ModelMapper modelMapper) {
        this.roleRepository = roleRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public RoleDto createRole(RoleDto role) {
        if(roleRepository.existsByName(role.getName())) {
            throw new IllegalArgumentException("El rol ya existe");
        }

        Role role1 = new Role();
        role1.setName(role.getName());
        roleRepository.save(role1);
        return modelMapper.map(role1, RoleDto.class);
    }

    @Override
    public List<RoleDto> getRoles() {
        List<Role> roles = roleRepository.findAll();
        List<RoleDto> roleDtos = new ArrayList<>();
        for (Role role : roles) {
            roleDtos.add(modelMapper.map(role, RoleDto.class));
        }
        return roleDtos;
    }
}
