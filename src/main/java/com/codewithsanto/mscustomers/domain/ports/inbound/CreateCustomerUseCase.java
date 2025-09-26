package com.codewithsanto.mscustomers.domain.ports.inbound;

import com.codewithsanto.mscustomers.domain.model.Customer;

import java.util.Optional;

public interface CreateCustomerUseCase {
    Customer createCustomer(Customer customer);
    Optional<Customer> getCustomerById(String id);
}