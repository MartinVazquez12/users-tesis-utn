package com.ps.users_contacts.controllers;

import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.PostUserDto;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("")
    public ResponseEntity<GetUserDto> postUser(@RequestBody PostUserDto user) {
        GetUserDto usuario = userService.createUser(user);
        if(usuario == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("")
    public ResponseEntity<List<GetUserDto>> getUsers(@RequestParam(required = false) Long id) {
        List<GetUserDto> usuario = userService.getUsers(id);
        if(usuario.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(usuario);
    }

}
