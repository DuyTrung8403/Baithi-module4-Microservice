package com.rikkei.microservice.eventservice.service;

import com.rikkei.microservice.eventservice.entity.Event;
import com.rikkei.microservice.eventservice.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    public Event findById(Long id) {
        return eventRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found"));
    }

    public Event reduceSeat(Long id){
        Event event = findById(id);
        if(event.getAvailableSeats() == null || event.getAvailableSeats() <= 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No available seats");
        }
        event.setAvailableSeats(event.getAvailableSeats() - 1);
        return eventRepository.save(event);
    }
}
