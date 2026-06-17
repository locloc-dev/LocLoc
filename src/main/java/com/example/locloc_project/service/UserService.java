package com.example.locloc_project.service;

import com.example.locloc_project.entity.User;

import java.util.List;

public interface UserService {

    User register(User user);

    User findByEmail(String email);

    User getById(Long id);

    User getCurrentUser();

    List<User> getAllUsers();

    User changeRole(Long id, String role);

    User setEnabled(Long id, boolean enabled);

    void deleteUser(Long id);
}