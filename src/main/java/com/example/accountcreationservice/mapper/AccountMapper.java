package com.example.accountcreationservice.mapper;

import com.example.accountcreationservice.dto.AccountRequest;
import com.example.accountcreationservice.dto.AccountResponse;
import com.example.accountcreationservice.model.Account;

public class AccountMapper {

    public static Account toEntity(AccountRequest request) {
        return Account.builder()
                .customerName(request.getCustomerName())
                .customerMobile(request.getCustomerMobile())
                .customerEmail(request.getCustomerEmail())
                .address1(request.getAddress1())
                .address2(request.getAddress2())
                .accountType(request.getAccountType())
                .build();
    }

    public static AccountResponse toResponse(Account account) {
        return AccountResponse.builder()
                .id(account.getId())
                .customerName(account.getCustomerName())
                .customerMobile(account.getCustomerMobile())
                .customerEmail(account.getCustomerEmail())
                .address1(account.getAddress1())
                .address2(account.getAddress2())
                .accountType(account.getAccountType())
                .build();
    }
}