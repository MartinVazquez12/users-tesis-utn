package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.repositories.RoleRepository;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository userRepository;
    private final ModelMapper modelMapper;

    public RoleServiceImpl(RoleRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public Role createRole(Role role) {
        return null;
    }

    @Override
    public Role getRoles() {
        return null;
    }
}
