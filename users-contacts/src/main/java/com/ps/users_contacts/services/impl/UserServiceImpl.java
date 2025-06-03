package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.*;
import com.ps.users_contacts.entities.Contact;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.mappers.UserMapper;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.services.RoleService;
import com.ps.users_contacts.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.CharBuffer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final RoleService roleService;
    private final RestTemplate restTemplate;

    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder, UserMapper userMapper, RoleService roleService, RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
        this.roleService = roleService;
        this.restTemplate = restTemplate;
    }

    @Override
    public UserDto createUser(PostUserDto user) {//Guardar User y su Contact
        if (userRepository.existsByEmailIgnoreCase(user.getEmail())) {
            throw new IllegalArgumentException("Usuario con ese Email ya existe");
        }
        if (userRepository.existsByDni(user.getDni())) {
            throw new IllegalArgumentException("Usuario con ese Dni ya existe");
        }
        if(user == null){
            return null;
        }
        User u = new User();
        u.setEmail(user.getEmail());
        u.setFirstName(user.getFirstName());
        u.setLastName(user.getLastName());
        u.setCreatedAt(LocalDateTime.now());

        u.setBirthDate(user.getBirthDate());
        u.setDni(user.getDni());
        u.setPassword(
                passwordEncoder.encode(CharBuffer.wrap(user.getPassword()))
        );

        Contact contact = new Contact();
        contact.setAddress(user.getAddress());
        contact.setPhone(user.getPhone());
        contact.setUser(u);
        u.setContact(contact);
        User userSaved = userRepository.save(u);


        UserDto getUserDto = modelMapper.map(user, UserDto.class);
        getUserDto.setId(userSaved.getId());

        //Le doy por defecto el rol de Usuario normal
        roleService.giveRoleToUser(userSaved.getId(), Arrays.asList(2L));

        return getUserDto;
    }

    @Override
    public List<GetUserDto> getUsers(Long id) { //Traer todos o solo los del param
        if(id == null) {
            List<User> users = userRepository.findAll();
            List<GetUserDto> userDtos = new ArrayList<>();
            for (User user : users) {
                GetUserDto getUserDto = modelMapper.map(user, GetUserDto.class);
                getUserDto.setAddress(user.getContact().getAddress());
                getUserDto.setPhone(user.getContact().getPhone());
                userDtos.add(getUserDto);
            }
            return userDtos;
        }

        Optional<User> user = userRepository.findById(id);
        if(!user.isPresent()) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        GetUserDto getUserDtoS = modelMapper.map(user.get(), GetUserDto.class);
        getUserDtoS.setAddress(user.get().getContact().getAddress());
        getUserDtoS.setPhone(user.get().getContact().getPhone());

        return Arrays.asList(getUserDtoS);
    }

    @Override
    public GetUserDto updateUser(UpdateUserDto updatedUser) { //Updatear User y Contact
        if(!userRepository.existsById(updatedUser.getId())) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        Optional<User> u = userRepository.findById(updatedUser.getId());
        if(u.isEmpty()) {
            return null;
        }
        User user = u.get();
        user.getContact().setAddress(updatedUser.getAddress());
        user.getContact().setPhone(updatedUser.getPhone());
        userRepository.save(user);

        GetUserDto returnUser = modelMapper.map(user, GetUserDto.class);
        returnUser.setAddress(user.getContact().getAddress());
        returnUser.setPhone(user.getContact().getPhone());

        return returnUser;//Revisar
    }

    @Override
    public void deleteUser(Long id) {
        if(!userRepository.existsById(id)) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        Optional<User> userToDelete = userRepository.findById(id);
        if(userToDelete.isEmpty()) {
            return;
        }
        userRepository.deleteById(id);


        //Hay que borrar los datos de talleres y roles (Conexion con Microservicio Talleres)

        System.out.println("Usuario Eliminado");
    }

    @Override
    public UserDto login(CredentialsDto credentials) {
        User user = userRepository.findByEmailIgnoreCase(credentials.login());
        if(user == null) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        //Encoder (HASH)
        if(passwordEncoder.matches(CharBuffer.wrap(credentials.password()), user.getPassword())) {
            return userMapper.toUserDto(user);
        }
        throw new IllegalArgumentException("Contraseña incorrecta");
    }

    @Override
    public void changePassword(ChangePasswordDto changePasswordDto) {
        String url = "http://localhost:8082/token/validate-token-return?token=" + changePasswordDto.getToken();

        String email = restTemplate.getForObject(url, String.class);

        System.out.println("Email asociado al token: " + email);

        User user = userRepository.findByEmailIgnoreCase(email);
        if(user == null) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        user.setPassword(
                passwordEncoder.encode(CharBuffer.wrap(changePasswordDto.getNewPassword()))
        );
        userRepository.save(user);
        System.out.println("Password cambiado");
    }
}
