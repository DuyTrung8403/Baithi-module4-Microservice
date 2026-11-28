package com.rikkei.microservice.customerservice.controller;

import com.rikkei.microservice.customerservice.dto.BookingRequest;
import com.rikkei.microservice.customerservice.enntity.Customer;
import com.rikkei.microservice.customerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping("/book")
    public Customer bookEvent(@RequestBody BookingRequest req) {
        return customerService.bookEvent(req);
    }
}
