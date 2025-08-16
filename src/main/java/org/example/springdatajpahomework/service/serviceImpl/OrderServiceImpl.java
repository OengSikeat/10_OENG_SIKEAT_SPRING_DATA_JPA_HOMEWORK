package org.example.springdatajpahomework.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.springdatajpahomework.Enum.Direction;
import org.example.springdatajpahomework.Enum.OrderProperty;
import org.example.springdatajpahomework.Enum.Status;
import org.example.springdatajpahomework.exception.NotFoundException;
import org.example.springdatajpahomework.model.dto.request.OrderItemRequest;
import org.example.springdatajpahomework.model.dto.request.OrderRequest;
import org.example.springdatajpahomework.model.dto.response.OrderResponse;
import org.example.springdatajpahomework.model.dto.shared.resource.PagedResponseList;
import org.example.springdatajpahomework.model.entity.Customer;
import org.example.springdatajpahomework.model.entity.Order;
import org.example.springdatajpahomework.model.entity.OrderItem;
import org.example.springdatajpahomework.model.entity.Product;
import org.example.springdatajpahomework.repository.CustomerRepository;
import org.example.springdatajpahomework.repository.OrderRepository;
import org.example.springdatajpahomework.repository.ProductRepository;
import org.example.springdatajpahomework.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request, Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer not found: " + customerId));

        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(Status.PENDING);
        order.setItems(new ArrayList<>());

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest it : request.getItems()) {

            Product p = productRepository.findById(it.getProductId())
                    .orElseThrow(() -> new NotFoundException("Product not found: " + it.getProductId()));

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(p);
            oi.setQuantity(it.getQuantity());

            order.getItems().add(oi);

            BigDecimal unit = p.getUnitPrice();
            total = total.add(unit.multiply(BigDecimal.valueOf(it.getQuantity())));
        }

        order.setTotalAmount(total);

        Order saved = orderRepository.save(order);
        return saved.toResponse();
    }

    @Override
    public PagedResponseList getAllOrdersByCustomerId(Long customerId, int page, int size, OrderProperty sortBy, Direction direction) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new NotFoundException("Customer not found: " + customerId));
        Sort sort = Sort.by(
                Sort.Direction.fromString(direction.name()),
                sortBy.name().toLowerCase()
        );
        Pageable pageable = PageRequest.of(page - 1, size,sort);
        Page<Order> orderPage = orderRepository.findByCustomer_Id(customerId, pageable);
        return PagedResponseList.from(orderPage, Order::toResponse);
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Order not found: " + id)
        ).toResponse();
    }

    @Override
    public OrderResponse updateOrderStatusById(Long id, Status status) {
        Order order = orderRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Order not found: " + id)
        );
        order.setStatus(status);
        return orderRepository.save(order).toResponse();
    }

    @Override
    public OrderResponse deleteOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Order not found: " + id)
        );
        orderRepository.delete(order);
        return null;
    }

}
