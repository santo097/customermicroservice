package com.codewithsanto.mscustomers.adapter.outbound;

import com.codewithsanto.mscustomers.domain.model.Customer;
import com.codewithsanto.mscustomers.domain.ports.outbound.CustomerRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CustomerJpaAdapter implements CustomerRepositoryPort {

    private final SpringDataCustomerRepository repository;

    @Override
    public Customer save(Customer customer) {
        // Convert Domain -> Entity
        CustomerEntity entity = new CustomerEntity(
                null, // 👈 force null so DB generates the ID
                customer.getName(),
                customer.getEmail()
        );

        CustomerEntity saved = repository.save(entity);

        // Convert Entity -> Domain
        return new Customer(saved.getId(), saved.getName(), saved.getEmail());
    }
}