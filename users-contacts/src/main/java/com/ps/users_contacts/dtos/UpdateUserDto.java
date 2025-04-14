package com.ps.users_contacts.dtos;

import lombok.Data;


@Data
public class UpdateUserDto {
    private Long id;
    private String phone;
    private String address;
}
