package com.cookieclicker.backend.api;

import com.cookieclicker.backend.model.Helper;
import com.cookieclicker.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cookieclicker.backend.model.User;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/addUser")
    public ResponseEntity<Map<String, String>> insertUser(@RequestBody User user) {
        return userService.addUser(user);
    }
}
