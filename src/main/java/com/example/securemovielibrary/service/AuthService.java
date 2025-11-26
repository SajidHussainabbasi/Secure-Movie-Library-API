package com.example.securemovielibrary.service;

import com.example.securemovielibrary.dto.LoginRequestDTO;
import com.example.securemovielibrary.dto.LoginResponseDTO;
import com.example.securemovielibrary.dto.RegisterRequestDTO;
import com.example.securemovielibrary.exception.EmailAlreadyExistsException;
import com.example.securemovielibrary.exception.UserNotFoundException;
import com.example.securemovielibrary.model.Role;
import com.example.securemovielibrary.model.User;
import com.example.securemovielibrary.repository.UserRepository;
import com.example.securemovielibrary.security.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, JwtUtils jwtUtils, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
        this.passwordEncoder = passwordEncoder;
    }

    // -------------------------------------------------------
    // REGISTER NEW USER
    // -------------------------------------------------------
    public void register(RegisterRequestDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException(dto.getEmail());
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.USER);  // Default role

        userRepository.save(user);
    }

    // -------------------------------------------------------
    // LOGIN + RETURN JWT TOKEN
    // -------------------------------------------------------
    public LoginResponseDTO login(LoginRequestDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new UserNotFoundException(dto.getEmail()));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        String token = jwtUtils.generateToken(
                user.getEmail(),
                Map.of(
                        "userId", user.getId(),
                        "role", user.getRole().name()
                )
        );

        return new LoginResponseDTO(token);
    }
}

