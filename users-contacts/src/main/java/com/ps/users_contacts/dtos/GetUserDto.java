package com.ps.users_contacts.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class GetUserDto {
    private String firstName;
    private String lastName;
    private String email;
    private String dni;
    private LocalDate birthDate;
    private LocalDateTime createdAt;
    private LocalDateTime deactivatedAt;
    private Boolean status;
    private String phone;
    private String address;
}
