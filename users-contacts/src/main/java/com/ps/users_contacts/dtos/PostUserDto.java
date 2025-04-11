package com.ps.users_contacts.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PostUserDto {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String dni;
    private LocalDate birthDate;
    private String phone;
    private String address;
}
