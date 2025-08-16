package org.example.springdatajpahomework.model.dto.response;

import lombok.*;
import org.example.springdatajpahomework.Enum.Status;
import org.example.springdatajpahomework.model.entity.Customer;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long orderId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private Status status;
    private CustomerResponse customer;
    private List<ProductResponse> product;
}
