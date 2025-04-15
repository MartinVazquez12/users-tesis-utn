package com.ps.users_contacts.controllers;

import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.GiveRolDto;
import com.ps.users_contacts.dtos.PostUserDto;
import com.ps.users_contacts.dtos.RoleDto;
import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.entities.UserRole;
import com.ps.users_contacts.services.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
@CrossOrigin
public class RoleController {
    private final RoleService roleService;
    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping("/post")
    public ResponseEntity<RoleDto> postRole(@RequestBody RoleDto rol) {
        RoleDto role = roleService.createRole(rol);
        if(role == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(role);
    }

    @GetMapping("/get")
    public ResponseEntity<List<RoleDto>> getRoles() {
        List<RoleDto> roles = roleService.getRoles();
        if(roles.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(roles);
    }

    @PostMapping("/give")
    public ResponseEntity<GiveRolDto> addRoleToUser(@RequestParam Long userId, @RequestBody List<Long> rolesToGive) {
        GiveRolDto givenRoles = roleService.giveRoleToUser(userId, rolesToGive);
        if(givenRoles == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(givenRoles);
    }

    @GetMapping("/get-by-user")
    public ResponseEntity<List<RoleDto>> getRolesbyUser(@RequestParam Long userId) {
        List<RoleDto> roles = roleService.getRolesByUserId(userId);
        if(roles.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(roles);
    }


}
