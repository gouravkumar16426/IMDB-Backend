package com.example.IMDB.controller;

import com.example.IMDB.dto.UserResponseDTO;
import com.example.IMDB.entity.User;
import com.example.IMDB.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 1. Register User
    @PostMapping("/register")
    public UserResponseDTO registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // 2. Get All Users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    // 3. Get User By ID
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // 4. Update User
    @PutMapping("/{id}")
    public UserResponseDTO updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    // 5. Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }
    // 2. Make User Admin
    @PutMapping("/make-admin/{email}")
    public UserResponseDTO makeAdmin(@PathVariable String email) {
        return userService.makeAdmin(email);
}
}