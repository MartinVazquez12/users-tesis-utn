package com.ps.users_contacts.services.impl;

import com.ps.users_contacts.dtos.GetUserDto;
import com.ps.users_contacts.dtos.PostUserDto;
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
    private final ContactRepository contactRepository;
    private final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, ContactRepository contactRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.contactRepository = contactRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public GetUserDto createUser(PostUserDto user) {//Guardar User y su Contact
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Usuario con ese Email ya existe");
        }
        if(user == null){
            return null;
        }
        User u = new User();
        u.setEmail(user.getEmail());
        u.setFirstName(user.getFirstName());
        u.setLastName(user.getLastName());
        u.setCreatedAt(LocalDateTime.now());
        u.setDeactivatedAt(null);
        u.setBirthDate(user.getBirthDate());
        u.setDni(user.getDni());
        u.setPassword(user.getPassword());
        u.setStatus(true);
        Contact contact = new Contact();
        contact.setAddress(user.getAddress());
        contact.setPhone(user.getPhone());
        contact.setUser(u);
        u.setContact(contact);
        userRepository.save(u);


        GetUserDto getUserDto = modelMapper.map(user, GetUserDto.class);
        getUserDto.setCreatedAt(u.getCreatedAt());
        getUserDto.setDeactivatedAt(u.getDeactivatedAt());
        getUserDto.setStatus(u.getStatus());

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
    public User updateUser(User user) { //Updatear User y Contact
        return null;
    }

    @Override
    public void deleteUser(Long id) {//Hay que borrar los datos de talleres y roles

    }
}
