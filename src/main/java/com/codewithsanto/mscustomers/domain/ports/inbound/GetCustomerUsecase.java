package com.codewithsanto.mscustomers.domain.ports.inbound;

import com.codewithsanto.mscustomers.domain.model.Customer;

import java.util.Optional;

public interface GetCustomerUsecase {
    Optional<Customer> getCustomerById(String id);
}
