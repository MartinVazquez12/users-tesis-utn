package com.ps.users_contacts.mappers;

import com.ps.users_contacts.dtos.UserDto;
import com.ps.users_contacts.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toUserDto(User user);
}
