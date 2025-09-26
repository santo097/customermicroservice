package com.codewithsanto.mscustomers.application.usecases;

import com.codewithsanto.mscustomers.domain.model.Customer;
import com.codewithsanto.mscustomers.domain.ports.inbound.GetCustomerUsecase;
import com.codewithsanto.mscustomers.domain.ports.outbound.CustomerRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetCustomerUsecaseImpl implements GetCustomerUsecase {
    private final CustomerRepositoryPort customerRepository;

    public GetCustomerUsecaseImpl(CustomerRepositoryPort customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        return customerRepository.findById(id);
    }

}
