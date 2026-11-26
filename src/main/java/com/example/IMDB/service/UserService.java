package com.example.IMDB.service;

import com.example.IMDB.entity.User;
import com.example.IMDB.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.IMDB.dto.UserResponseDTO;
import com.example.IMDB.entity.enums.Role;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // 1. Register User
    public UserResponseDTO registerUser(User user) {

    user.setPassword(passwordEncoder.encode(user.getPassword()));


    if (user.getEmail().equals("gaurav16426@gmail.com")) {
        user.setRole(Role.ADMIN);
    }

    User savedUser = userRepository.save(user);

    return convertToDTO(savedUser);
}

    // 2. Get All Users
    public List<UserResponseDTO> getAllUsers() {
    return userRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .toList();
}

    // 3. Get User By ID
   public UserResponseDTO getUserById(Long id) {

    User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));

    return convertToDTO(user);
}

    // 4. Update User
    public UserResponseDTO updateUser(Long id, User updatedUser) {

    User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));

    existingUser.setName(updatedUser.getName());
    existingUser.setEmail(updatedUser.getEmail());
    existingUser.setAge(updatedUser.getAge());

    if (updatedUser.getPassword() != null &&
            !updatedUser.getPassword().isBlank()) {

        existingUser.setPassword(
                passwordEncoder.encode(updatedUser.getPassword())
        );
    }

    User savedUser = userRepository.save(existingUser);

    return convertToDTO(savedUser);
}

    // 5. Delete User
    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }

        userRepository.deleteById(id);
    }
//yha user entity ko DTo me convert krre hain
    private UserResponseDTO convertToDTO(User user) {

    UserResponseDTO dto = new UserResponseDTO();

    dto.setId(user.getId());
    dto.setName(user.getName());
    dto.setEmail(user.getEmail());
    dto.setAge(user.getAge());

    return dto;
}

//yha existing user ko admin bnadia
public UserResponseDTO makeAdmin(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    user.setRole(Role.ADMIN);

    User savedUser = userRepository.save(user);

    return convertToDTO(savedUser);
}
}