package com.ps.users_contacts.services;

import com.ps.users_contacts.dtos.*;
import com.ps.users_contacts.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    UserDto createUser(PostUserDto user);
    List<GetUserDto> getUsers(Long id);
    GetUserDto updateUser(UpdateUserDto user);
    void deleteUser(Long id);
    UserDto login(CredentialsDto credentials);
    void changePassword(ChangePasswordDto changePasswordDto);
}
