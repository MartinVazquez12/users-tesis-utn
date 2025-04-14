package com.ps.users_contacts.services;

import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.PostUserDto;
import com.ps.users_contacts.dtos.UpdateUserDto;
import com.ps.users_contacts.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    GetUserDto createUser(PostUserDto user);
    List<GetUserDto> getUsers(Long id);
    GetUserDto updateUser(UpdateUserDto user);
    void deleteUser(Long id);
}
