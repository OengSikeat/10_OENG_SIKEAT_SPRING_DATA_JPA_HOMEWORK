package org.example.springdatajpahomework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.Enum.OrderProperty;
import org.example.springdatajpahomework.Enum.Status;
import org.example.springdatajpahomework.model.dto.request.OrderRequest;
import org.example.springdatajpahomework.model.dto.response.OrderResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.ApiResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.BaseResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;
import org.example.springdatajpahomework.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController extends BaseResponse {
    private final OrderService orderService;

    @PostMapping("/customers/{customer-id}")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@RequestBody @Valid OrderRequest request, @PathVariable("customer-id") Long customerId) {
        return responseEntity("Order created successfully", HttpStatus.CREATED,orderService.createOrder(request,customerId));
    }

    @GetMapping("/customers/{customer-id}")
    public ResponseEntity<ApiResponse<PagedResponseList>> getAllOrders(@PathVariable("customer-id") Long customerId,@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size, @RequestParam OrderProperty sortBy, @RequestParam Direction direction) {
        return responseEntity("Order list retrieved successfully",HttpStatus.OK,orderService.getAllOrdersByCustomerId(customerId,page,size,sortBy,direction));
    }
    @GetMapping("/{order-id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable("order-id") Long id) {
        return responseEntity("Order "+id+ " retrieved successfully.",HttpStatus.OK,orderService.getOrderById(id));
    }

    @PutMapping("/{order-id}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatusById(@PathVariable("order-id") Long id, @RequestParam Status status) {
        return responseEntity("Order "+id+ " updated successfully."
                ,HttpStatus.OK
                ,orderService.updateOrderStatusById(id,status));
    }

    @DeleteMapping("/{order-id}")
    public ResponseEntity<ApiResponse<OrderResponse>> deleteOrderById(@PathVariable("order-id") Long id) {
        return responseEntity("Order "+id+ " deleted successfully.",HttpStatus.OK,orderService.deleteOrderById(id));
    }
}
