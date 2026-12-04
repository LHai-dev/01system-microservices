package com.mptc.training.ecommerce.customer.restapi.controller;


import com.mptc.training.ecommerce.core.PageResponse;
import com.mptc.training.ecommerce.customer.client.dto.UserResponse;
import com.mptc.training.ecommerce.customer.client.feign.UserFeignClient;
import com.mptc.training.ecommerce.customer.domain.dto.CustomerResult;
import com.mptc.training.ecommerce.customer.domain.dto.GetCustomersQuery;
import com.mptc.training.ecommerce.customer.domain.usecase.GetAllCustomersUseCase;
import com.mptc.training.ecommerce.customer.domain.usecase.GetCustomerByIdUseCase;
import com.mptc.training.ecommerce.customer.restapi.dto.CustomerResponse;
import com.mptc.training.ecommerce.customer.restapi.mapper.CustomerWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerQueryController {

    private final UserFeignClient userFeignClient;
    private final GetAllCustomersUseCase getAllCustomersUseCase;
    private final GetCustomerByIdUseCase getCustomerByIdUseCase;
    private final CustomerWebMapper customerWebMapper;


    @GetMapping("/{id}")
    public CustomerResponse getByIdWithCache(@PathVariable UUID id) {
        CustomerResult result = getCustomerByIdUseCase.execute(id);
        return customerWebMapper.toCustomerResponse(result);
    }


    @GetMapping
    public PageResponse<CustomerResponse> getAll(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25") int size
    ) {
        PageResponse<CustomerResult> result = getAllCustomersUseCase.execute(new GetCustomersQuery(page, size));
        return customerWebMapper.toCustomerResponse(result);
    }


    @GetMapping("/check-user/{userId}")
    public UserResponse checkUser(@PathVariable String userId) {
        return userFeignClient.getById(userId);
    }

}