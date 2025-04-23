package com.ps.users_contacts.repositories;

import com.ps.users_contacts.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByDni(String dni);
    boolean existsByEmailIgnoreCase(String email);
    User findByEmailIgnoreCase(String email);
}
