package org.example.springdatajpahomework.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.Enum.ProductProperty;
import org.example.springdatajpahomework.exception.NotFoundException;
import org.example.springdatajpahomework.model.dto.request.CustomerRequest;
import org.example.springdatajpahomework.model.dto.request.ProductRequest;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;
import org.example.springdatajpahomework.model.dto.response.ProductResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;
import org.example.springdatajpahomework.model.entity.Product;
import org.example.springdatajpahomework.repository.ProductRepository;
import org.example.springdatajpahomework.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Product product = request.toEntity();
        return productRepository.save(product).toResponse();
    }

    @Override
    public PagedResponseList getAllProducts(int page, int size, ProductProperty sortBy, Direction direction) {
        Sort sort = Sort.by(
                Sort.Direction.fromString(direction.name()),
                sortBy.name().toLowerCase()
        );
        Pageable pageable = PageRequest.of(page-1, size, sort);
        Page<Product> productPage = productRepository.findAll(pageable);
        return PagedResponseList.from(productPage,Product::toResponse);
    }

    @Override
    public ProductResponse getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Product with id " + id + " not found.")
        ).toResponse();
    }

    @Override
    public ProductResponse updateProductById(Long id, ProductRequest request) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Product with id " + id + " not found.")
        );
        product.setName(request.getName());
        product.setUnitPrice(request.getUnitPrice());
        product.setDescription(request.getDescription());
        return productRepository.save(product).toResponse();
    }

    @Override
    public ProductResponse deleteProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Product with id " + id + " not found.")
        );
        productRepository.delete(product);
        return null;
    }
}
