package com.codewithsanto.mscustomers.domain.ports.outbound;

import com.codewithsanto.mscustomers.domain.model.Customer;

import java.util.Optional;

import java.util.Optional;

public interface CustomerRepositoryPort {
    Customer save(Customer customer);
    Optional<Customer> findById(String id);
}


