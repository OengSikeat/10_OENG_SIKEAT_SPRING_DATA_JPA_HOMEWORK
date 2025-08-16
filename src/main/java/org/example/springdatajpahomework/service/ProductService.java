package org.example.springdatajpahomework.service;

import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.Enum.ProductProperty;
import org.example.springdatajpahomework.model.dto.request.CustomerRequest;
import org.example.springdatajpahomework.model.dto.request.ProductRequest;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;
import org.example.springdatajpahomework.model.dto.response.ProductResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);

    PagedResponseList getAllProducts(int page, int size, ProductProperty sortBy, Direction direction);


    ProductResponse getProductById(Long id);

    ProductResponse updateProductById(Long id, ProductRequest request);

    ProductResponse deleteProductById(Long id);
}
