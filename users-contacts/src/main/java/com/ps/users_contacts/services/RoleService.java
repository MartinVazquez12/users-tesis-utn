package com.ps.users_contacts.services;

import com.ps.users_contacts.entities.Role;
import org.springframework.stereotype.Service;

@Service
public interface RoleService {
    public Role createRole(Role role);
    public Role getRoles();
}
