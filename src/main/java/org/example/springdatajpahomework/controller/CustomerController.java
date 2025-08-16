package org.example.springdatajpahomework.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.springdatajpahomework.Enum.CustomerProperty;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.model.dto.request.CustomerRequest;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.ApiResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.BaseResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;
import org.example.springdatajpahomework.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController extends BaseResponse {
    private final CustomerService customerService;


    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@RequestBody @Valid CustomerRequest request) {
        return responseEntity("Customer has been created successfully", HttpStatus.CREATED, customerService.registerCustomer(request));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseList>> getAllCustomers(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size, @RequestParam CustomerProperty sortBy, @RequestParam Direction direction) {
        return responseEntity("Customer list retrieved successfully.", HttpStatus.OK,customerService.getAllCustomers(page,size,sortBy,direction));
    }

    @GetMapping("/{customer-id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable("customer-id") Long id) {
        return responseEntity("Customer "+id+ " retrieved successfully.",HttpStatus.OK,customerService.getCustomerById(id));
    }

    @PutMapping("/{customer-id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomerById(@PathVariable("customer-id") Long id, @RequestBody @Valid CustomerRequest request) {
        return responseEntity("Customer "+id+ " updated successfully."
                ,HttpStatus.OK
                ,customerService.updateCustomerById(id,request));
    }

    @DeleteMapping("/{customer-id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> deleteCustomerById(@PathVariable("customer-id") Long id) {
        return responseEntity("Customer "+id+ " deleted successfully.",HttpStatus.OK,customerService.deleteCustomerById(id));
    }
}
