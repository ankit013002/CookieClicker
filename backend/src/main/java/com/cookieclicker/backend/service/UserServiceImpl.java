package com.cookieclicker.backend.service;

import com.cookieclicker.backend.model.User;
import com.cookieclicker.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public ResponseEntity<Map<String, String>> addUser(User user) {
        try {
            userRepository.save(user);
            var name = user.getName();
            var statusMessage = String.format("%s saved successfully", name);
            return ResponseEntity.ok(
                    Map.of(
                            "Status", "success",
                            "Message", statusMessage,
                            "code", "200"
                    )
            );
        } catch (Exception e) {
            System.err.println("Error in inserting user");
            return ResponseEntity.status(500).body(Map.of(
                    "status", "error",
                    "Message", "Error in inserting user",
                    "code", "500"
            ));
        }
    }
}
