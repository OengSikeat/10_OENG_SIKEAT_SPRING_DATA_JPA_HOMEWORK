package org.example.springdatajpahomework.repository;

import org.example.springdatajpahomework.model.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
    Page<Order> findByCustomer_Id(Long customerId, Pageable pageable);
}
