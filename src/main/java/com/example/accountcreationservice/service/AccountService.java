package com.example.accountcreationservice.service;

import com.example.accountcreationservice.dto.AccountRequest;
import com.example.accountcreationservice.dto.AccountResponse;
import com.example.accountcreationservice.dto.AccountCreationResponse;

import java.util.List;

public interface AccountService {

    AccountCreationResponse create(AccountRequest request);

    AccountResponse getById(Long id);

    List<AccountResponse> getAll();
}