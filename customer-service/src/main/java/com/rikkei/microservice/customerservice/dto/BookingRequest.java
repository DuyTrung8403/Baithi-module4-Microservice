package com.rikkei.microservice.customerservice.dto;

import lombok.Data;

@Data
public class BookingRequest {
    private Long customerId;
    private Long eventId;
}
