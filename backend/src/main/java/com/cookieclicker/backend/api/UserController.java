package com.cookieclicker.backend.api;

import com.cookieclicker.backend.model.Helper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cookieclicker.backend.model.User;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UserController {

    @GetMapping
    public List<User> getUsers() {
        return List.of(
                new User(1, "Alice", "alice@example.com", "password123", 150,
                        List.of(
                                new Helper(null, "Grandma", 1, null),
                                new Helper(null, "Oven", 1, null)
                        )
                ),
                new User(2, "Bob", "bob@example.com", "securePass", 300,
                        List.of(
                                new Helper(null, "Cursor", 2, null),
                                new Helper(null, "Farm", 1, null),
                                new Helper(null, "Factory", 1, null)
                        )
                ),
                new User(3, "Charlie", "charlie@example.com", "charlie123", 75,
                        List.of(
                                new Helper(null, "Cursor", 1, null)
                        )
                ),
                new User(4, "Diana", "diana@example.com", "diana!pass", 500,
                        List.of(
                                new Helper(null, "Mine", 1, null),
                                new Helper(null, "Shipment", 1, null),
                                new Helper(null, "Alchemy Lab", 1, null)
                        )
                ),
                new User(5, "Eve", "eve@example.com", "evepass321", 1000,
                        List.of(
                                new Helper(null, "Portal", 1, null),
                                new Helper(null, "Time Machine", 1, null),
                                new Helper(null, "Antimatter Condenser", 1, null)
                        )
                )
        );
    }
}
