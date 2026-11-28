package com.rikkei.microservice.eventservice.repository;

import com.rikkei.microservice.eventservice.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
