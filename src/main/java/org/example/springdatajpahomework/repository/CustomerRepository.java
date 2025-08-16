package org.example.springdatajpahomework.repository;

import org.example.springdatajpahomework.model.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
