package org.example.springdatajpahomework.service;

import org.example.springdatajpahomework.Enum.CustomerProperty;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.model.dto.request.CustomerRequest;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;

public interface CustomerService {
    CustomerResponse registerCustomer(CustomerRequest request);


    PagedResponseList getAllCustomers(int page, int size, CustomerProperty sortBy, Direction direction);

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomerById(Long id, CustomerRequest request);

    CustomerResponse deleteCustomerById(Long id);
}
