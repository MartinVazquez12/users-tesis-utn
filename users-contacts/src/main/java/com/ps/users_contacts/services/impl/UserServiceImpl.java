package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.PostUserDto;
import com.ps.users_contacts.dtos.UpdateUserDto;
import com.ps.users_contacts.entities.Contact;
import com.ps.users_contacts.entities.User;
import com.ps.users_contacts.repositories.ContactRepository;
import com.ps.users_contacts.repositories.UserRepository;
import com.ps.users_contacts.services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public GetUserDto createUser(PostUserDto user) {//Guardar User y su Contact
        if (userRepository.existsByEmail(user.getEmail())) {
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
        u.setPassword(user.getPassword());

        Contact contact = new Contact();
        contact.setAddress(user.getAddress());
        contact.setPhone(user.getPhone());
        contact.setUser(u);
        u.setContact(contact);
        User userSaved = userRepository.save(u);


        GetUserDto getUserDto = modelMapper.map(user, GetUserDto.class);
        getUserDto.setId(userSaved.getId());
        getUserDto.setCreatedAt(u.getCreatedAt());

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
}
