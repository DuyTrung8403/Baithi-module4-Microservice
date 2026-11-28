package com.rikkei.microservice.customerservice.repository;

import com.rikkei.microservice.customerservice.enntity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
