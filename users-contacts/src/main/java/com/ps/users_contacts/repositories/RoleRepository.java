package com.ps.users_contacts.repositories;

import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Boolean existsByName(String name);
}
