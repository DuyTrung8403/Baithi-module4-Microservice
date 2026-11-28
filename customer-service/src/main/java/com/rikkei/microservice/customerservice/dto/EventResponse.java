package com.rikkei.microservice.customerservice.dto;

import lombok.Data;

@Data
public class EventResponse {
    private Long id;
    private String eventName;
    private Integer availableSeats;
    private Integer ticketPrice;
}
