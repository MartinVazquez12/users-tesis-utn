package com.ps.users_contacts.services;

import com.ps.users_contacts.dtos.GiveRolDto;
import com.ps.users_contacts.dtos.RoleDto;
import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.entities.UserRole;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RoleService {
    RoleDto createRole(RoleDto role);
    List<RoleDto> getRoles();
    GiveRolDto giveRoleToUser(Long userId, List<Long> rolesToGive);
    List<RoleDto> getRolesByUserId(Long userId);
}
