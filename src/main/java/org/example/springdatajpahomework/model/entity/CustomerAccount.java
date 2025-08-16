package org.example.springdatajpahomework.model.entity;


import jakarta.persistence.*;
import lombok.*;
import org.example.springdatajpahomework.model.dto.response.CustomerAccountResponse;

@Entity
@Table(name="customer_accounts")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerAccount {

    @Id
    private Long id;

    private String userName;

    private String password;

    @Column(name = "is_active")
    private Boolean isActive;


    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Customer customer;

    public CustomerAccountResponse toResponse() {
        return CustomerAccountResponse.builder()
                .userName(userName)
                .password(password)
                .isActive(isActive)
                .build();
    }
}
