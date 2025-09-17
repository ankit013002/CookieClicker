package com.cookieclicker.backend.service;

import com.cookieclicker.backend.model.User;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface UserService {
    List<User> getAllUsers();

    ResponseEntity<Map<String, String>> addUser(User user);
}
