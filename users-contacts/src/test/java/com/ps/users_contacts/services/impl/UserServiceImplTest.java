package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.PostUserDto;
import com.ps.users_contacts.dtos.UpdateUserDto;
import com.ps.users_contacts.dtos.UserDto;
import com.ps.users_contacts.entities.Contact;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.mappers.UserMapper;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.services.RoleService;
import com.ps.users_contacts.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.nio.CharBuffer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    public UserServiceImpl userServiceImpl;

    @Mock
    public UserRepository userRepository;

    @Mock
    public ModelMapper modelMapper;

    @Mock
    public UserMapper userMapper;

    @Mock
    public PasswordEncoder passwordEncoder;

    @Mock
    public RoleService roleService;

    User user;
    User user2;
    List<User> users;

    UserDto userDto;

    GetUserDto getUserDto;
    GetUserDto getUserDto2;
    List<GetUserDto> getUserDtos;

    UpdateUserDto updateUserDto;
    PostUserDto postUserDto;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userServiceImpl = new UserServiceImpl(userRepository, modelMapper, passwordEncoder, userMapper, roleService);

        postUserDto = new PostUserDto();
        postUserDto.setFirstName("Juan");
        postUserDto.setLastName("Pérez");
        postUserDto.setEmail("juan@example.com");
        postUserDto.setDni("12345678");
        postUserDto.setPassword(passwordEncoder.encode("pass456"));
        postUserDto.setBirthDate(LocalDate.of(1990, 1, 1));
        postUserDto.setPhone("123456789");
        postUserDto.setAddress("Calle Falsa 123");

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
        contact.setPhone(postUserDto.getPhone());
        contact.setAddress(postUserDto.getAddress());
        contact.setUser(user);
        user.setContact(contact);



        user2 = new User();
        user2.setId(2L);
        user2.setFirstName("Ana");
        user2.setLastName("García");
        user2.setEmail("ana@example.com");
        user2.setDni("87654321");
        user2.setPassword("encrypted-password");
        user2.setBirthDate(LocalDate.of(1995, 6, 15));
        user2.setCreatedAt(LocalDateTime.now());
        Contact contact2 = new Contact();
        contact.setPhone(postUserDto.getPhone());
        contact.setAddress(postUserDto.getAddress());
        contact.setUser(user2);
        user2.setContact(contact2);

        users = List.of(user, user2);


        userDto = UserDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .login(user.getEmail())
                .token("")
                .build();


        getUserDto = new GetUserDto();
        getUserDto.setId(user.getId());
        getUserDto.setFirstName(user.getFirstName());
        getUserDto.setLastName(user.getLastName());
        getUserDto.setEmail(user.getEmail());
        getUserDto.setDni(user.getDni());
        getUserDto.setBirthDate(user.getBirthDate());
        getUserDto.setCreatedAt(user.getCreatedAt());
        getUserDto.setPhone("123456789");
        getUserDto.setAddress("Calle Falsa 123");


        getUserDto2 = new GetUserDto();
        getUserDto2.setId(user2.getId());
        getUserDto2.setFirstName(user2.getFirstName());
        getUserDto2.setLastName(user2.getLastName());
        getUserDto2.setEmail(user2.getEmail());
        getUserDto2.setDni(user2.getDni());
        getUserDto2.setBirthDate(user2.getBirthDate());
        getUserDto2.setCreatedAt(user2.getCreatedAt());
        getUserDto2.setPhone("987654321");
        getUserDto2.setAddress("Av. Siempre Viva 742");


        getUserDtos = List.of(getUserDto, getUserDto2);


        updateUserDto = new UpdateUserDto();
        updateUserDto.setId(user.getId());
        updateUserDto.setPhone("5551234");
        updateUserDto.setAddress("Nueva dirección 321");


    }

    @Test
    void createUserNoErrors() {

        PostUserDto postUserDto = new PostUserDto();
        postUserDto.setFirstName("Juan");
        postUserDto.setLastName("Pérez");
        postUserDto.setEmail("juan@example.com");
        postUserDto.setDni("12345678");
        postUserDto.setPassword("password123");
        postUserDto.setBirthDate(LocalDate.of(1990, 1, 1));
        postUserDto.setPhone("123456789");
        postUserDto.setAddress("Calle Falsa 123");

        User userEntity = new User();
        userEntity.setId(1L);
        userEntity.setFirstName(postUserDto.getFirstName());
        userEntity.setLastName(postUserDto.getLastName());
        userEntity.setEmail(postUserDto.getEmail());
        userEntity.setDni(postUserDto.getDni());
        userEntity.setBirthDate(postUserDto.getBirthDate());
        userEntity.setPassword("encrypted-password");
        userEntity.setCreatedAt(LocalDateTime.now());

        Contact contact = new Contact();
        contact.setPhone(postUserDto.getPhone());
        contact.setAddress(postUserDto.getAddress());
        contact.setUser(userEntity);
        userEntity.setContact(contact);

        UserDto expectedDto = UserDto.builder()
                .id(1L)
                .firstName("Juan")
                .lastName("Pérez")
                .login("juan@example.com")
                .token("")
                .build();

        when(userRepository.existsByEmailIgnoreCase(postUserDto.getEmail())).thenReturn(false);
        when(userRepository.existsByDni(postUserDto.getDni())).thenReturn(false);
        when(passwordEncoder.encode(any(CharSequence.class))).thenReturn("encrypted-password");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User u = invocation.getArgument(0);
            u.setId(1L);
            return u;
        });
        when(modelMapper.map(postUserDto, UserDto.class)).thenReturn(expectedDto);

        UserDto result = userServiceImpl.createUser(postUserDto);

        assertNotNull(result);
        assertEquals(expectedDto.getFirstName(), result.getFirstName());
        assertEquals(expectedDto.getLastName(), result.getLastName());
        assertEquals(expectedDto.getLogin(), result.getLogin());

        verify(userRepository).existsByEmailIgnoreCase(postUserDto.getEmail());
        verify(userRepository).existsByDni(postUserDto.getDni());
        verify(passwordEncoder, times(2)).encode(any(CharSequence.class));
        verify(userRepository).save(any(User.class));
        verify(modelMapper).map(postUserDto, UserDto.class);
        verify(roleService).giveRoleToUser(1L, Arrays.asList(2L));
    }

    @Test
    void createUser_EmailAlreadyExists() {
        PostUserDto postUserDto = new PostUserDto();
        postUserDto.setEmail("duplicado@example.com");
        postUserDto.setDni("12345678");
        postUserDto.setPassword("password123");

        when(userRepository.existsByEmailIgnoreCase(postUserDto.getEmail())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userServiceImpl.createUser(postUserDto)
        );

        assertEquals("Usuario con ese Email ya existe", exception.getMessage());

        //Verificamos que no siga con otras operaciones
        verify(userRepository, never()).existsByDni(anyString());
        verify(userRepository, never()).save(any());
        verify(roleService, never()).giveRoleToUser(anyLong(), anyList());
    }

    @Test
    void getUsers_WithoutId() {
        when(userRepository.findAll()).thenReturn(users);
        when(modelMapper.map(user, GetUserDto.class)).thenReturn(getUserDto);
        when(modelMapper.map(user2, GetUserDto.class)).thenReturn(getUserDto2);
        //when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        //when(modelMapper.map(user, GetUserDto.class)).thenReturn(getUserDto);

        List<GetUserDto> usersReturns = userServiceImpl.getUsers(null);
        assertNotNull(usersReturns);
        assertEquals(2, usersReturns.size());

        verify(userRepository, times(1)).findAll();
        verify(modelMapper, times(1)).map(user, GetUserDto.class);
        verify(modelMapper, times(1)).map(user2, GetUserDto.class);

    }
    @Test
    void getUsers_WithId() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(modelMapper.map(user, GetUserDto.class)).thenReturn(getUserDto);

        List<GetUserDto> usersReturns = userServiceImpl.getUsers(1L);
        assertNotNull(usersReturns);
        assertEquals(1, usersReturns.size());

        verify(userRepository, times(1)).findById(1L);
        verify(modelMapper, times(1)).map(user, GetUserDto.class);
    }

    @Test
    void updateUser() {
        when(userRepository.existsById(1L)).thenReturn(true);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(modelMapper.map(user, GetUserDto.class)).thenReturn(getUserDto);

        GetUserDto getUser = userServiceImpl.updateUser(updateUserDto);
        assertNotNull(getUser);
        verify(userRepository, times(1)).existsById(1L);
        verify(userRepository, times(1)).findById(1L);
        verify(modelMapper, times(1)).map(user, GetUserDto.class);

    }

    @Test
    void deleteUser() {
        when(userRepository.existsById(2L)).thenReturn(true);
        when(userRepository.findById(2L)).thenReturn(Optional.of(user));
        Long id = user2.getId();

        userServiceImpl.deleteUser(id);

        verify(userRepository, times(1)).deleteById(id);

    }
}