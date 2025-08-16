package org.example.springdatajpahomework.model.entity;


import jakarta.persistence.*;
import lombok.*;
import org.example.springdatajpahomework.model.dto.response.CustomerResponse;

@Entity
@Table(name = "customers")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String address;

    @Column(name = "phone_number")
    private Long phoneNumber;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "customer",orphanRemoval = true)
    private CustomerAccount customerAccount;


    public CustomerResponse toResponse() {
        return CustomerResponse.builder()
                .id(id)
                .name(name)
                .address(address)
                .phoneNumber(phoneNumber)
                .customerAccountResponse(customerAccount.toResponse())
                .build();
    }
}
