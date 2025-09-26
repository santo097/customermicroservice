package com.codewithsanto.mscustomers.application.usecases;

import com.codewithsanto.mscustomers.domain.model.Customer;
import com.codewithsanto.mscustomers.domain.ports.inbound.CreateCustomerUseCase;
import com.codewithsanto.mscustomers.domain.ports.outbound.CustomerRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CreateCustomerUsecaseImpl implements CreateCustomerUseCase {

    private final CustomerRepositoryPort repository;

    @Override
    public Customer createCustomer(Customer customer) {
        if (customer.getName() == null || customer.getEmail() == null) {
            throw new IllegalArgumentException("Name and email are required");
        }
        return repository.save(customer);
    }
}