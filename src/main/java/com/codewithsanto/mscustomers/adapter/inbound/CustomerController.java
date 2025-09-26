package com.codewithsanto.mscustomers.adapter.inbound;

import com.codewithsanto.mscustomers.domain.model.Customer;
import com.codewithsanto.mscustomers.domain.ports.inbound.CreateCustomerUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;

    @PostMapping
    public Customer create(@RequestBody Customer customer) {
        return createCustomerUseCase.createCustomer(customer);
    }

    @GetMapping("/{id}")
    public Customer get(@PathVariable String id) {
        return createCustomerUseCase.getCustomerById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
}
