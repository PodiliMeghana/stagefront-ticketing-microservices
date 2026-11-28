package com.stagefront.event.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @GetMapping
    public List> getEvents() {
        return List.of(
            Map.of("id", 1, "name", "StageFront Concert", "availableSeats", 250),
            Map.of("id", 2, "name", "Championship Finals", "availableSeats", 500)
        );
    }

    @GetMapping("/{id}/seats")
    public Map<String, Object> getSeatAvailability(@PathVariable int id) {
        return Map.of("eventId", id, "status", "HOLD_ACTIVE", "availableSeats", 250);
    }
}
