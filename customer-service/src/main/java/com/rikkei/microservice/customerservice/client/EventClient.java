package com.rikkei.microservice.customerservice.client;

import com.rikkei.microservice.customerservice.dto.EventResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "event-service")
public interface EventClient {
    @GetMapping("/api/events/{id}")
    EventResponse getEventById(@PathVariable("id") Long id);

    @PutMapping("/api/events/{id}/reduce-seat")
    EventResponse reduceSeat(@PathVariable("id") Long id);
}
