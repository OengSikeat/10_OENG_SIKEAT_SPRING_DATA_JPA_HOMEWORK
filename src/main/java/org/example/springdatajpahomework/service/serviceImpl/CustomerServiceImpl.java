package org.example.springdatajpahomework.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.springdatajpahomework.Enum.CustomerProperty;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.exception.NotFoundException;
import org.example.springdatajpahomework.model.dto.request.CustomerRequest;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;
import org.example.springdatajpahomework.model.entity.Customer;
import org.example.springdatajpahomework.model.entity.CustomerAccount;
import org.example.springdatajpahomework.repository.CustomerRepository;
import org.example.springdatajpahomework.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse registerCustomer(CustomerRequest request) {
        Customer customer = request.toEntity();
        CustomerAccount customerAccount = request.getCustomerAccountRequest().tnEntity();
        customerAccount.setCustomer(customer);
        customer.setCustomerAccount(customerAccount);
        return customerRepository.save(customer).toResponse();
    }

    @Override
    public PagedResponseList<CustomerResponse> getAllCustomers(int page, int size, CustomerProperty sortBy, Direction direction) {
        Sort sort = Sort.by(
                Sort.Direction.fromString(direction.name()),
                sortBy.name().toLowerCase()
        );
        Pageable pageable = PageRequest.of(page - 1, size,sort);
        Page<Customer> customerPage = customerRepository.findAll(pageable);
        return PagedResponseList.from(customerPage, Customer::toResponse);
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer Not found"))
                .toResponse();
    }

    @Override
    public CustomerResponse updateCustomerById(Long id, CustomerRequest request) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer Not found"));
        customer.setName(request.getName());
        customer.setAddress(request.getAddress());
        customer.setPhoneNumber(request.getPhoneNumber());
        customer.getCustomerAccount().setCustomer(customer);
        return customerRepository.save(customer).toResponse();
    }

    @Override
    public CustomerResponse deleteCustomerById(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer Not found"));
        customerRepository.delete(customer);
        return null;
    }
}
