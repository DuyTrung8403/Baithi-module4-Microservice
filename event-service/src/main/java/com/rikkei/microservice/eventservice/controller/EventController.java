package com.rikkei.microservice.eventservice.controller;

import com.rikkei.microservice.eventservice.entity.Event;
import com.rikkei.microservice.eventservice.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.findAll();
    }

    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        return eventService.findById(id);
    }

    @PutMapping("/{id}/reduce-seat")
    public Event reduceSeat(@PathVariable Long id) {
        return eventService.reduceSeat(id);
    }
}
