package com.cookieclicker.backend.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cookieclicker.backend.model.User;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UserController {

    @GetMapping
    public List<User> getUsers(){
        return List.of(
                new User(1, "Alice", "alice@example.com", "password123", 150, List.of("Grandma", "Oven")),
                new User(2, "Bob", "bob@example.com", "securePass", 300, List.of("Cursor", "Farm", "Factory")),
                new User(3, "Charlie", "charlie@example.com", "charlie123", 75, List.of("Cursor")),
                new User(4, "Diana", "diana@example.com", "diana!pass", 500, List.of("Mine", "Shipment", "Alchemy Lab")),
                new User(5, "Eve", "eve@example.com", "evepass321", 1000, List.of("Portal", "Time Machine", "Antimatter Condenser"))
        );
    }
}
