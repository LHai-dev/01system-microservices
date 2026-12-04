package com.mptc.training.ecommerce.customer.domain.dto;

import lombok.Builder;

import java.util.UUID;

public record CreateCustomerCommand(
        String userId,
        UUID customerId,
        String username,
        String familyName,
        String givenName,
        String email,
        String phoneNumber
) {
}