package com.rikkei.microservice.eventservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "events")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "event_name", nullable = false)
    private String eventName;
    @Column(name = "available_seats", nullable = false)
    private Integer availableSeats ;
    @Column(name = "ticket_price", nullable = false)
    private Integer ticketPrice;
}
