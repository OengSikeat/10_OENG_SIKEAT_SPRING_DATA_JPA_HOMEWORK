package org.example.springdatajpahomework.model.dto.request;


import com.fasterxml.jackson.annotation.JsonUnwrapped;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.example.springdatajpahomework.model.entity.Customer;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {


    @Size(max = 255, message = "name cannot exceed 255")
    @NotBlank(message = "name is required")
    private String name;

    @Schema(defaultValue = "Phnom Penh")
    @NotBlank(message = "address is required")
    @Size(max = 255, message = "Address cannot exceed 255")
    private String address;

    @Schema(defaultValue = "016696951")
    @NotNull(message = "phone number is required")
    private Long phoneNumber;

    @JsonUnwrapped
    @Valid
    private CustomerAccountRequest customerAccountRequest;

    public Customer toEntity() {
        return new Customer(
                null,
                this.name,
                this.address,
                this.phoneNumber,
                null
        );
    }
}
