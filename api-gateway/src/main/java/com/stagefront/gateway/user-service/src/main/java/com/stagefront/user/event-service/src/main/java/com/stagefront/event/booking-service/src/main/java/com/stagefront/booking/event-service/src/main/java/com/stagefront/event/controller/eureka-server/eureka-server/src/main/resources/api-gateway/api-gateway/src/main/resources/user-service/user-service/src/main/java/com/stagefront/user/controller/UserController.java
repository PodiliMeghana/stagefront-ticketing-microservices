package com.stagefront.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping
    public List> getUsers() {
        return List.of(
            Map.of("id", 101, "name", "Aarav Sharma", "role", "ATTENDEE"),
            Map.of("id", 102, "name", "Meghana Podili", "role", "ORGANIZER")
        );
    }

    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable int id) {
        return Map.of("id", id, "name", "StageFront User", "status", "ACTIVE");
    }
}
