package org.example.springdatajpahomework.model.entity;
import jakarta.persistence.*;
import lombok.*;
import org.example.springdatajpahomework.Enum.Status;
import org.example.springdatajpahomework.model.dto.response.OrderResponse;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import java.util.List;
@Entity
@Table(name = "orders")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate = LocalDateTime.now();

    @Column(name = "total_amount", precision = 19, scale = 4, nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items;

    public OrderResponse toResponse() {
        return OrderResponse.builder()
                .orderId(id)
                .orderDate(orderDate)
                .totalAmount(totalAmount)
                .status(status)
                .customer(customer.toResponse())
                .product(
                        items.stream()
                                .map(oi -> oi.getProduct().toResponse())
                                .toList()
                )
                .build();
    }
}