package org.example.springdatajpahomework.model.dto.response;

import com.fasterxml.jackson.annotation.*;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponse {

    private Long id;

    private String name;

    private String address;

    private Long phoneNumber;

    @JsonUnwrapped
    private CustomerAccountResponse customerAccountResponse;
}
