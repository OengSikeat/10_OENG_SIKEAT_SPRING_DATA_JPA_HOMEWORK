package org.example.springdatajpahomework.model.dto.response;


import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerAccountResponse {

    private String userName;

    private String password;

    private Boolean isActive;
}
