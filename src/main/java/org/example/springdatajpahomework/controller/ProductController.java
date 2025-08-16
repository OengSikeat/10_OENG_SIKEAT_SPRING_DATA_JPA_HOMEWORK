package org.example.springdatajpahomework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.Enum.ProductProperty;
import org.example.springdatajpahomework.model.dto.request.CustomerRequest;
import org.example.springdatajpahomework.model.dto.request.ProductRequest;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;
import org.example.springdatajpahomework.model.dto.response.ProductResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.ApiResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.BaseResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;
import org.example.springdatajpahomework.model.entity.Product;
import org.example.springdatajpahomework.service.OrderService;
import org.example.springdatajpahomework.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController extends BaseResponse {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@RequestBody @Valid ProductRequest request) {
        return responseEntity("Product created successfully", HttpStatus.CREATED,productService.createProduct(request));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseList>> getAllProducts(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size, @RequestParam ProductProperty sortBy, @RequestParam Direction direction) {
        return responseEntity("Product list retrieved successfully",HttpStatus.OK,productService.getAllProducts(page,size,sortBy,direction));
    }
    @GetMapping("/{product-id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable("product-id") Long id) {
        return responseEntity("CProduct"+id+ " retrieved successfully.",HttpStatus.OK,productService.getProductById(id));
    }

    @PutMapping("/{product-id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProductById(@PathVariable("product-id") Long id, @RequestBody @Valid ProductRequest request) {
        return responseEntity("Product "+id+ " updated successfully."
                ,HttpStatus.OK
                ,productService.updateProductById(id,request));
    }

    @DeleteMapping("/{product-id}")
    public ResponseEntity<ApiResponse<ProductResponse>> deleteOrderById(@PathVariable("product-id") Long id) {
        return responseEntity("Product "+id+ " deleted successfully.",HttpStatus.OK,productService.deleteProductById(id));
    }
}
