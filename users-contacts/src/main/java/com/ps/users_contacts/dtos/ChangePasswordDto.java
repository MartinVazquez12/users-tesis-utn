package com.ps.users_contacts.dtos;

import lombok.Data;

@Data
public class ChangePasswordDto {
    private String token;
    private String newPassword;
}
