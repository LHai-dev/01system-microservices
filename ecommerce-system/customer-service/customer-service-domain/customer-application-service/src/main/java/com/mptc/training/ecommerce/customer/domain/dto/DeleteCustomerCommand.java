package com.mptc.training.ecommerce.customer.domain.dto;

import java.util.UUID;

public record DeleteCustomerCommand(
        UUID customerId
) {
}