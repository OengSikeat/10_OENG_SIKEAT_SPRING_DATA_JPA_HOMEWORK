package org.example.springdatajpahomework.repository;

import org.example.springdatajpahomework.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product,Long> {
}
