package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.GiveRolDto;
import com.ps.users_contacts.dtos.RoleDto;
import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.entities.UserRole;
import com.ps.users_contacts.repositories.RoleRepository;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.repositories.UserRoleRepository;
import com.ps.users_contacts.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public RoleServiceImpl(RoleRepository roleRepository, UserRoleRepository userRoleRepository, UserRepository userRepository, ModelMapper modelMapper) {
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
        this.userRepository = userRepository;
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

    @Override
    public GiveRolDto giveRoleToUser(Long userId, List<Long> rolesToGive) {
        User user = userRepository.findById(userId).orElse(null);
        if(user == null) {
            throw new IllegalArgumentException("El usuario no existe");
        }
        GiveRolDto giveRole = new GiveRolDto();
        giveRole.setUser(user.getFirstName() + " " + user.getLastName());
        List<String> stringRoles = new ArrayList<>();
        for(Long roleId : rolesToGive) {
            Role role = roleRepository.findById(roleId).orElse(null);
            if(role == null) {
                return null;
            }
            UserRole userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(role);
            stringRoles.add(role.getName());
            userRoleRepository.save(userRole);
        }
        giveRole.setRole(stringRoles);

        return giveRole;
    }

    @Override
    public List<RoleDto> getRolesByUserId(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if(user == null) {
            return null;
        }
        List<UserRole> userRoles = userRoleRepository.findByUser(user);
        List<RoleDto> roleDtos = new ArrayList<>();
        for (UserRole userRole : userRoles) {
            roleDtos.add(modelMapper.map(userRole.getRole(), RoleDto.class));
        }

        return roleDtos;
    }
}
