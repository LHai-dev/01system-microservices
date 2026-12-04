package com.mptc.training.ecommerce.customer.domain.usecase;


import com.mptc.training.ecommerce.customer.domain.dto.CustomerResult;
import com.mptc.training.ecommerce.customer.domain.exception.CustomerDomainException;
import com.mptc.training.ecommerce.customer.domain.mapper.CustomerDomainMapper;
import com.mptc.training.ecommerce.customer.domain.port.output.CustomerRepository;
import com.mptc.training.ecommerce.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetCustomerByIdUseCase {

    private final CustomerRepository customerRepository;
    private final CustomerDomainMapper customerDomainMapper;

    public CustomerResult execute(UUID id) {
        return customerRepository.findByIdWithCache(new CustomerId(id))
                .orElseThrow(() -> new CustomerDomainException("Customer not found"));
    }

}