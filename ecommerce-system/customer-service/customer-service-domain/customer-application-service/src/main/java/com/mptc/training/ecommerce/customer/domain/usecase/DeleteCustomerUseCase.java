package com.mptc.training.ecommerce.customer.domain.usecase;

import com.mptc.training.ecommerce.customer.domain.dto.DeleteCustomerCommand;
import com.mptc.training.ecommerce.customer.domain.port.output.CustomerRepository;
import com.mptc.training.ecommerce.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteCustomerUseCase {

    private final CustomerRepository customerRepository;

    public void execute(DeleteCustomerCommand deleteCustomerCommand) {
        CustomerId customerId = new CustomerId(deleteCustomerCommand.customerId());
        customerRepository.deleteById(customerId);
    }

}