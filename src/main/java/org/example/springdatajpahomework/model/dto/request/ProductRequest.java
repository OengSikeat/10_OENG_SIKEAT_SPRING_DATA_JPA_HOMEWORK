package org.example.springdatajpahomework.model.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;
import org.example.springdatajpahomework.model.entity.Product;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @Size(max = 255, message = "name cannot exceed 255")
    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "price is required")
    @Positive(message = "price cannot be 0 or negative")
    private BigDecimal unitPrice;

    private String description;

    public Product toEntity() {
        return new Product(
                null,
                this.name,
                this.unitPrice,
                this.description,
                null
        );
    }
}
