package org.example.springdatajpahomework.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.springdatajpahomework.model.dto.response.ProductResponse;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "unit_price", precision = 19, scale = 4, nullable = false)
    private BigDecimal unitPrice;


    private String description;

    @OneToMany(mappedBy = "product")
    private List<OrderItem> orderItems;

    public ProductResponse toResponse() {
        return ProductResponse.builder()
                .id(id)
                .name(name)
                .unitPrice(unitPrice)
                .description(description)
                .build();
    }
}
