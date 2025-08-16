package org.example.springdatajpahomework.model.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemId implements Serializable {

    private Long orderId;

    private Long productId;
}
