package com.example.accountcreationservice.service.impl;

import com.example.accountcreationservice.dto.AccountRequest;
import com.example.accountcreationservice.dto.AccountResponse;
import com.example.accountcreationservice.dto.AccountCreationResponse;
import com.example.accountcreationservice.exception.ResourceNotFoundException;
import com.example.accountcreationservice.mapper.AccountMapper;
import com.example.accountcreationservice.model.Account;
import com.example.accountcreationservice.repository.AccountRepository;
import com.example.accountcreationservice.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    @Override
    public AccountCreationResponse create(AccountRequest request) {

        Account account = Account.builder()
                .customerName(request.getCustomerName())
                .customerMobile(request.getCustomerMobile())
                .customerEmail(request.getCustomerEmail())
                .address1(request.getAddress1())
                .address2(request.getAddress2())
                .accountType(request.getAccountType())
                .build();

        Account saved = repository.save(account);

        return new AccountCreationResponse(
                saved.getId(),
                "200",
                "Customer account created"
        );
    }

    @Override
    public AccountResponse getById(Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        return AccountMapper.toResponse(account);
    }

    @Override
    public List<AccountResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(AccountMapper::toResponse)
                .collect(Collectors.toList());
    }
}