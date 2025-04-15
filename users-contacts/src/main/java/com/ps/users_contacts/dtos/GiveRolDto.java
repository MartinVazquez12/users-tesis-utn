package com.ps.users_contacts.dtos;

import lombok.Data;

import java.util.List;

@Data
public class GiveRolDto {
    private String user;
    private List<String> role;
}
