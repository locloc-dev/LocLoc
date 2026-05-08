package com.example.locloc_project.service;

import com.example.locloc_project.entity.User;

public interface UserService {

    User register(User user);

    User findByEmail(String email);

    User getById(Long id);

    User getCurrentUser();
}