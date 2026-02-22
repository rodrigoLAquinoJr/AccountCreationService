package com.example.accountcreationservice.dto;

import com.example.accountcreationservice.model.AccountType;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AccountRequest {

    @NotBlank(message = "Customer name is required")
    @Size(max = 50)
    private String customerName;

    @NotBlank(message = "Customer mobile is required")
    @Size(max = 20)
    private String customerMobile;

    @NotBlank(message = "Customer email is required")
    @Email(message = "Invalid email format")
    @Size(max = 50)
    private String customerEmail;

    @NotBlank(message = "Customer address is required")
    @Size(max = 100)
    private String address1;

    @Size(max = 100)
    private String address2;

    @NotNull(message = "Account type is required")
    private AccountType accountType;
}