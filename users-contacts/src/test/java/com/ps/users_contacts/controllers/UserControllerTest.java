package com.ps.users_contacts.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ps.users_contacts.configs.UserAuthProvider;
import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.UpdateUserDto;
import com.ps.users_contacts.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @Mock
    private UserAuthProvider userAuthProvider;

    private ObjectMapper objectMapper;

    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userController = new UserController(userService, userAuthProvider);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
        objectMapper = new ObjectMapper();


    }

    @Test
    void postUser() {
    }

    @Test
    void getUsers_withValidId() throws Exception {
        GetUserDto userDto = new GetUserDto();
        userDto.setId(1L);
        userDto.setFirstName("Juan");
        userDto.setLastName("Pérez");
        userDto.setEmail("juan@example.com");
        userDto.setDni("12345678");
        userDto.setBirthDate(LocalDate.of(1990, 1, 1));
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setPhone("123456789");
        userDto.setAddress("Calle Falsa 123");

        when(userService.getUsers(1L)).thenReturn(List.of(userDto));

        mockMvc.perform(get("/user/get")
                        .param("id", "1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("Juan"))
                .andExpect(jsonPath("$[0].email").value("juan@example.com"));

        verify(userService, times(1)).getUsers(1L);
    }

    @Test
    void getUsers_BadRequest() throws Exception {
        when(userService.getUsers(null)).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/user/get")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        verify(userService, times(1)).getUsers(null);
    }

    @Test
    void updateUser() throws Exception {
        UpdateUserDto updateUserDto = new UpdateUserDto();
        updateUserDto.setId(1L);
        updateUserDto.setPhone("123456789");
        updateUserDto.setAddress("Calle falsa 123");

        GetUserDto updatedUser = new GetUserDto();
        updatedUser.setId(1L);
        updatedUser.setFirstName("Juan");
        updatedUser.setLastName("Pérez");

        when(userService.updateUser(any(UpdateUserDto.class))).thenReturn(updatedUser);

        mockMvc.perform(put("/user/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateUserDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Juan"))
                .andExpect(jsonPath("$.lastName").value("Pérez"));

        verify(userService, times(1)).updateUser(any(UpdateUserDto.class));
    }


    @Test
    void deleteUser() throws Exception {
        mockMvc.perform(delete("/user/delete")
                        .param("id", "1"))
                .andExpect(status().isOk());

        verify(userService, times(1)).deleteUser(1L);
    }

}