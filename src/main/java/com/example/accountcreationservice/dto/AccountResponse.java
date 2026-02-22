package com.example.accountcreationservice.dto;

import com.example.accountcreationservice.model.AccountType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponse {

    private Long id;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private AccountType accountType;
}