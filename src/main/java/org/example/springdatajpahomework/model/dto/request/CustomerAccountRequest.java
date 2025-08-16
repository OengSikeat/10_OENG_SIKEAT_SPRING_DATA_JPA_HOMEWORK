package org.example.springdatajpahomework.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.example.springdatajpahomework.model.entity.CustomerAccount;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerAccountRequest {

    @Size(max = 255, message = "username cannot exceed 255")
    @NotBlank(message = "username is required")
    private String userName;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must contain at least one letter, one number, and be at least 8 characters long"
    )
    private String password;

    public CustomerAccount tnEntity(){
        return new CustomerAccount(null,this.userName,this.password,true,null);
    }
}
