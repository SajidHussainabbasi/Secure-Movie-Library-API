package com.example.securemovielibrary.mapper;

import com.example.securemovielibrary.dto.RegisterRequestDTO;
import com.example.securemovielibrary.model.Role;
import com.example.securemovielibrary.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Convert RegisterRequestDTO → User entity
    public User fromRegisterDto(RegisterRequestDTO dto, String hashedPassword) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(hashedPassword); // Already BCrypt hashed
        user.setRole(Role.USER);          // Default role
        return user;
    }

    // Optionally: Convert User → LoginResponseDTO (if you want)
    // public LoginResponseDTO toLoginResponse(User user, String token) { ... }
}


