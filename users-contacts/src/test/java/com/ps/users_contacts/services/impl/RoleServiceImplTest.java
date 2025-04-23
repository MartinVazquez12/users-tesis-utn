package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.GiveRolDto;
import com.ps.users_contacts.dtos.RoleDto;
import com.ps.users_contacts.entities.Contact;
import com.ps.users_contacts.entities.Role;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.entities.UserRole;
import com.ps.users_contacts.repositories.RoleRepository;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.repositories.UserRoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class RoleServiceImplTest {

    public RoleServiceImpl roleServiceImpl;

    @Mock
    public RoleRepository roleRepository;

    @Mock
    public UserRoleRepository userRoleRepository;

    @Mock
    public UserRepository userRepository;

    @Mock
    public ModelMapper modelMapper;

    User user;

    Role role;
    Role role2;
    List<Role> roleList;

    RoleDto roleDto;
    RoleDto roleDto2;
    List<RoleDto> roles;

    UserRole userRole;
    UserRole userRole2;

    List<UserRole> userRoles;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        roleServiceImpl = new RoleServiceImpl(roleRepository, userRoleRepository, userRepository, modelMapper);

        user = new User();
        user.setId(1L);
        user.setFirstName("Juan");
        user.setLastName("Pérez");
        user.setEmail("juan@example.com");
        user.setDni("12345678");
        user.setPassword("encrypted-password");
        user.setBirthDate(LocalDate.of(1990, 1, 1));
        user.setCreatedAt(LocalDateTime.now());
        Contact contact = new Contact();
        contact.setPhone("191439134143");
        contact.setAddress("calle loca");
        contact.setUser(user);
        user.setContact(contact);

        role = new Role();
        role.setId(1L);
        role.setName("ROLE_USER");

        roleDto = new RoleDto();
        roleDto.setId(1L);
        roleDto.setName("ROLE_USER");

        role2 = new Role();
        role2.setId(2L);
        role2.setName("ROLE_ADMIN");

        roleDto2 = new RoleDto();
        roleDto2.setId(2L);
        roleDto2.setName("ROLE_ADMIN");

        roles = new ArrayList<>();
        roles.add(roleDto);
        roles.add(roleDto2);

        roleList = new ArrayList<>();
        roleList.add(role);
        roleList.add(role2);

        userRole = new UserRole();
        userRole.setId(1L);
        userRole.setUser(user);
        userRole.setRole(role);

        userRole2 = new UserRole();
        userRole2.setId(2L);
        userRole2.setUser(user);
        userRole2.setRole(role2);

        userRoles = new ArrayList<>();
        userRoles.add(userRole);

    }

    @Test
    void createRole() {
        when(roleRepository.existsByName("ROLE_USER")).thenReturn(false);
        when(roleRepository.save(any(Role.class))).thenReturn(role);
        when(modelMapper.map(any(Role.class), eq(RoleDto.class))).thenReturn(roleDto);


        RoleDto roleReturns = roleServiceImpl.createRole(roleDto);

        assertNotNull(roleReturns);
        assertEquals(roleDto.getId(), roleReturns.getId());
        assertEquals(roleDto.getName(), roleReturns.getName());

        verify(roleRepository,times(1)).existsByName("ROLE_USER");
        verify(roleRepository,times(1)).save(any(Role.class));
        verify(modelMapper, times(1)).map(any(Role.class), eq(RoleDto.class));
    }

    @Test
    void getRoles() {
        when(roleRepository.findAll()).thenReturn(roleList);
        when(modelMapper.map(role, RoleDto.class)).thenReturn(roleDto);
        when(modelMapper.map(role2, RoleDto.class)).thenReturn(roleDto2);

        List<RoleDto> roles = roleServiceImpl.getRoles();

        assertNotNull(roles);
        assertEquals(roleDto.getId(), roles.get(0).getId());
        assertEquals(roleDto.getName(), roles.get(0).getName());
        verify(roleRepository,times(1)).findAll();
        verify(modelMapper,times(1)).map(role, RoleDto.class);
        verify(modelMapper,times(1)).map(role2, RoleDto.class);
    }

    @Test
    void giveRoleToUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(userRoleRepository.save(any(UserRole.class))).thenReturn(userRole);

        GiveRolDto result = roleServiceImpl.giveRoleToUser(1L, List.of(1L));

        assertNotNull(result);
        assertEquals("Juan Pérez", result.getUser());
        assertEquals(List.of("ROLE_USER"), result.getRole());

        verify(userRepository, times(1)).findById(1L);
        verify(roleRepository, times(1)).findById(1L);
        verify(userRoleRepository, times(1)).save(any(UserRole.class));


    }

    @Test
    void getRolesByUserId() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRoleRepository.findByUser(user)).thenReturn(userRoles);
        when(modelMapper.map(role, RoleDto.class)).thenReturn(roleDto);

        List<RoleDto> roles = roleServiceImpl.getRolesByUserId(1L);
        assertNotNull(roles);
        assertEquals(roleDto.getId(), roles.get(0).getId());
        assertEquals(roleDto.getName(), roles.get(0).getName());
        verify(userRepository, times(1)).findById(1L);
        verify(userRoleRepository, times(1)).findByUser(user);
        verify(modelMapper,times(1)).map(role, RoleDto.class);


    }
}