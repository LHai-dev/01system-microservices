package com.mptc.training.ecommerce.customer.restapi.controller;


import com.mptc.training.ecommerce.customer.domain.dto.*;
import com.mptc.training.ecommerce.customer.domain.usecase.CreateCustomerUseCase;
import com.mptc.training.ecommerce.customer.domain.usecase.DeactivateCustomerUseCase;
import com.mptc.training.ecommerce.customer.domain.usecase.DeleteCustomerUseCase;
import com.mptc.training.ecommerce.customer.domain.usecase.UpdateCustomerUseCase;
import com.mptc.training.ecommerce.customer.restapi.dto.CustomerCreateRequest;
import com.mptc.training.ecommerce.customer.restapi.dto.CustomerCreateResponse;
import com.mptc.training.ecommerce.customer.restapi.dto.CustomerUpdateRequest;
import com.mptc.training.ecommerce.customer.restapi.dto.CustomerUpdateResponse;
import com.mptc.training.ecommerce.customer.restapi.mapper.CustomerWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerCommandController {

    private final CustomerWebMapper customerWebMapper;
    private final CreateCustomerUseCase createCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final DeactivateCustomerUseCase deactivateCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerCreateResponse createCustomer(@Valid @RequestBody CustomerCreateRequest customerCreateRequest){
        CreateCustomerCommand createCustomerCommand = customerWebMapper.customerCreateRequestToCreateCustomerCommand(customerCreateRequest);
        CreateCustomerResult createCustomerResult = createCustomerUseCase.execute(createCustomerCommand);
        return customerWebMapper.createCustomerResultToCustomerCreateResponse(createCustomerResult);
    }

    @PutMapping("/{customerId}")
    public CustomerUpdateResponse updateCustomer(@PathVariable UUID customerId,
                                                 @Valid @RequestBody CustomerUpdateRequest customerUpdateRequest){
        UpdateCustomerCommand updateCustomerCommand = customerWebMapper.customerUpdateRequestToUpdateCustomerCommand(customerId, customerUpdateRequest);
        UpdateCustomerResult updateCustomerResult = updateCustomerUseCase.execute(updateCustomerCommand);
        return customerWebMapper.updateCustomerResultToCustomerUpdateResponse(updateCustomerResult);
    }

    @PatchMapping("/{customerId}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateCustomer(@PathVariable UUID customerId){
        deactivateCustomerUseCase.execute(new DeactivateCustomerCommand(customerId));
    }


    @DeleteMapping("/{customerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomerById(@PathVariable UUID customerId){
        deleteCustomerUseCase.execute(new DeleteCustomerCommand(customerId));
    }
}
