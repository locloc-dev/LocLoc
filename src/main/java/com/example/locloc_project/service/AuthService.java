package com.example.locloc_project.service;

import com.example.locloc_project.dto.AuthRequest;
import com.example.locloc_project.dto.AuthResponse;
import com.example.locloc_project.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest registerRequest);

    AuthResponse login(AuthRequest authRequest);
}