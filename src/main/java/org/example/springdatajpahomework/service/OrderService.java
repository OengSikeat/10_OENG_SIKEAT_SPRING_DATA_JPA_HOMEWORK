package org.example.springdatajpahomework.service;

import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.Enum.OrderProperty;
import org.example.springdatajpahomework.Enum.Status;
import org.example.springdatajpahomework.model.dto.request.OrderRequest;
import org.example.springdatajpahomework.model.dto.response.OrderResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request, Long customerId);

    PagedResponseList getAllOrdersByCustomerId(Long customerId, int page, int size, OrderProperty sortBy, Direction direction);

    OrderResponse getOrderById(Long id);

    OrderResponse updateOrderStatusById(Long id, Status request);

    OrderResponse deleteOrderById(Long id);
}
