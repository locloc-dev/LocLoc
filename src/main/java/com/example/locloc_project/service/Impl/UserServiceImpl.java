package com.example.locloc_project.service.Impl;

import com.example.locloc_project.config.SecurityUtils;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final SecurityUtils securityUtils;

    @Override
    public User register(User user) {
        log.info("Registering user with email: {}", user.getEmail());
        User savedUser = userRepository.save(user);
        log.info("User created with id: {}", savedUser.getId());
        return savedUser;
    }

    @Override
    public User findByEmail(String email) {
        log.debug("Fetching user by email: {}", email);

        return userRepository.findByEmail(email).orElseThrow(() -> {
            log.error("User not found with email: {}", email);
            return new RuntimeException("User not found");
        });
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User getCurrentUser() {
        String email = securityUtils.getCurrentUserEmail();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}