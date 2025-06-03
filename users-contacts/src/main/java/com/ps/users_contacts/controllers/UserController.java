package com.ps.users_contacts.controllers;

import com.ps.users_contacts.configs.UserAuthProvider;
import com.ps.users_contacts.dtos.*;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    private final UserService userService;
    private final UserAuthProvider userAuthProvider;

    public UserController(UserService userService, UserAuthProvider userAuthProvider) {
        this.userService = userService;
        this.userAuthProvider = userAuthProvider;
    }

    @PostMapping("/post")
    public ResponseEntity<UserDto> postUser(@RequestBody PostUserDto user) {
        UserDto usuario = userService.createUser(user);
        if(usuario == null) {
            return ResponseEntity.badRequest().body(null);
        }
        usuario.setToken(userAuthProvider.createToken(usuario));
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/get")
    public ResponseEntity<List<GetUserDto>> getUsers(@RequestParam(required = false) Long id) {
        List<GetUserDto> usuario = userService.getUsers(id);
        if(usuario.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(usuario);
    }

    @PutMapping("/update")
    public ResponseEntity<GetUserDto> updateUser(@RequestBody UpdateUserDto user) {
        GetUserDto usuario = userService.updateUser(user);
        if(usuario == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(usuario);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<GetUserDto> deleteUser(@RequestParam Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(null);
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> updateUserPassword(@RequestBody ChangePasswordDto changePasswordDto) {
        userService.changePassword(changePasswordDto);
        return ResponseEntity.ok().build();
    }

}
