package com.example.Springboot;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // Mock data storage
    private List<String> users = new ArrayList<>(Arrays.asList("John Doe", "Jane Doe"));

    // READ: Get all users
    @GetMapping
    public List<String> getAllUsers() {
        return users;
    }

    // CREATE: Add a user
    @PostMapping
    public String createUser(@RequestBody String name) {
        users.add(name);
        return "User created: " + name;
    }

    // UPDATE: Update a user by index
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestBody String newName) {
        if (id >= 0 && id < users.size()) {
            users.set(id, newName);
            return "User at index " + id + " updated to: " + newName;
        }
        return "User not found";
    }

    // DELETE: Remove a user by index
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        if (id >= 0 && id < users.size()) {
            String removedUser = users.remove(id);
            return "User deleted: " + removedUser;
        }
        return "User not found";
    }
}