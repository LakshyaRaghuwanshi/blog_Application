package com.spring_project.blog_Application.services;

import com.spring_project.blog_Application.domain.entities.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
