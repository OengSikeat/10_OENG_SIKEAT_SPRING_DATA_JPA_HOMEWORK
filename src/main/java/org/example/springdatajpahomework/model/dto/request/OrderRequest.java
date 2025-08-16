package org.example.springdatajpahomework.model.dto.request;

import jakarta.validation.Valid;
import lombok.*;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    @Valid
    private List<OrderItemRequest> items;
}
