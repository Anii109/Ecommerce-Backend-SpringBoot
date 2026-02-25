package com.example.ecommerce.service;

import com.example.ecommerce.dto.UserDTO;
import com.example.ecommerce.entity.users;
import com.example.ecommerce.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepo userRepo;


    public UserService(UserRepo userRepo) {

        this.userRepo = userRepo;
    }

    public users createUser(users u) {

        return userRepo.save(u);
    }

    public List<UserDTO> getAllUsers() {

        return userRepo.findAll().stream().map(user -> new UserDTO(
                user.getId(), user.getName(), user.getEmail()
        )).collect(Collectors.toList());
    }

    public UserDTO getUserById(Long id) {

        users user=userRepo.findById(id).orElseThrow(()-> new RuntimeException("USER NOT FOUND"));
        return new UserDTO(user.getId(), user.getName(), user.getEmail());
    }

}