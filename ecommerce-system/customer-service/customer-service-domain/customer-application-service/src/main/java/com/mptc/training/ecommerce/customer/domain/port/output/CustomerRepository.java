package com.mptc.training.ecommerce.customer.domain.port.output;


import com.mptc.training.ecommerce.core.PageResponse;
import com.mptc.training.ecommerce.customer.domain.dto.CustomerResult;
import com.mptc.training.ecommerce.domain.valueobject.CustomerId;
import com.mptc.training.ecommerce.customer.domain.entity.Customer;

import java.util.Optional;
public interface CustomerRepository {

    PageResponse<CustomerResult> findAll(int page, int size);

    CustomerResult save(Customer customer);

    Optional<Customer> findById(CustomerId customerId);

    Optional<CustomerResult> findByIdWithCache(CustomerId customerId);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    void deleteById(CustomerId customerId);

}
