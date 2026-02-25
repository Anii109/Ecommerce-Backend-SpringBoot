package com.example.ecommerce.controller;


import com.example.ecommerce.dto.UserDTO;
import com.example.ecommerce.entity.users;
import com.example.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {

        this.userService = userService;
    }


    //create user
    @PostMapping
    public users createUser(@RequestBody users user) {
        return userService.createUser(user);
    }

    //Get user By ID
    @GetMapping("/{userId}")
    public UserDTO getUser(@PathVariable Long userId) {

        return userService.getUserById(userId);
    }


    //Get all users
    @GetMapping
    public List<UserDTO> getUser() {

        return userService.getAllUsers();
    }
}
