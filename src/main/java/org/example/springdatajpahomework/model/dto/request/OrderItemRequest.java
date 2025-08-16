package org.example.springdatajpahomework.model.dto.request;

import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

    private Long productId;

    @Positive(message = "quantity cannot be 0 or negative")
    private Integer quantity;
}
