package com.ps.users_contacts.repositories;


import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.entities.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
}
