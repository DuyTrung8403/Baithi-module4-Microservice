package com.rikkei.microservice.customerservice.service;

import com.rikkei.microservice.customerservice.client.EventClient;
import com.rikkei.microservice.customerservice.dto.BookingRequest;
import com.rikkei.microservice.customerservice.dto.EventResponse;
import com.rikkei.microservice.customerservice.enntity.Customer;
import com.rikkei.microservice.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final EventClient eventClient;

    public Customer createCustomer(Customer customer) {
        if(customer.getBookedEvents() == null){
            customer.setBookedEvents(new ArrayList<>());
        }
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    public Customer bookEvent(BookingRequest req){
        Customer customer = getCustomerById(req.getCustomerId());

        EventResponse event = eventClient.getEventById(req.getEventId());
        if(event.getAvailableSeats() == null || event.getAvailableSeats() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No available seats");
        }

        eventClient.reduceSeat(req.getEventId());
        if(customer.getBookedEvents() == null){
            customer.setBookedEvents(new ArrayList<>());
        }
        customer.getBookedEvents().add(req.getEventId());
        return customerRepository.save(customer);
    }
}
