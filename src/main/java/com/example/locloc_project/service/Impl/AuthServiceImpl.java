package com.example.locloc_project.service.Impl;

import com.example.locloc_project.config.JwtService;
import com.example.locloc_project.dto.AuthRequest;
import com.example.locloc_project.dto.AuthResponse;
import com.example.locloc_project.dto.RegisterRequest;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.enums.Role;
import com.example.locloc_project.exception.ResourceNotFoundException;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {

        log.info("Registering user with email: {}", request.getEmail());

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .role(Role.valueOf(request.getRole()))
                .build();

        User savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser.getEmail());

        return new AuthResponse(token, savedUser.getRole().name(), savedUser.getId(), savedUser.getFirstName(), savedUser.getLastName());
    }

    @Override
    public AuthResponse login(AuthRequest request) {

        log.info("Authenticating user: {}", request.getEmail());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(token, user.getRole().name(), user.getId(), user.getFirstName(), user.getLastName());
    }
}
