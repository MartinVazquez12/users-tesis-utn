package com.ps.users_contacts.services;

import com.ps.users_contacts.dtos.RoleDto;
import com.ps.users_contacts.entities.Role;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RoleService {
    public RoleDto createRole(RoleDto role);
    public List<RoleDto> getRoles();
}
