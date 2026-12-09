package com.riderent.service;

import com.riderent.dto.AuthDtos.*;
import com.riderent.entity.User;
import com.riderent.exception.ApiException;
import com.riderent.repository.UserRepository;
import com.riderent.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email) || userRepository.existsByUsername(username)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Email or username already registered");
        }

        User user = User.builder()
                .username(username)
                .email(email)
                .fullName(request.resolvedFullName())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone() != null ? request.getPhone().trim() : "")
                .role("USER")
                .build();

        User saved = userRepository.save(user);
        String token = jwtService.generateToken(saved.getId(), saved.getUsername(), saved.getRole());

        return AuthResponse.builder()
                .message("User registered successfully!")
                .token(token)
                .user(DtoMapper.toUserDto(saved))
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        String identifier = request.resolvedIdentifier();
        if (identifier.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Missing credentials");
        }

        User user = userRepository.findByUsernameOrEmail(identifier, identifier.toLowerCase())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        String token = jwtService.generateToken(user.getId(), user.getUsername(), user.getRole());

        return AuthResponse.builder()
                .message("Login successful!")
                .token(token)
                .user(DtoMapper.toUserDto(user))
                .build();
    }

    public UserDto getCurrentUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        return DtoMapper.toUserDto(user);
    }
}
