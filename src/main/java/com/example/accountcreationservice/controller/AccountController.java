package com.example.accountcreationservice.controller;

import com.example.accountcreationservice.dto.AccountRequest;
import com.example.accountcreationservice.dto.AccountResponse;
import com.example.accountcreationservice.dto.AccountCreationResponse;
import com.example.accountcreationservice.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public AccountCreationResponse createAccount(
            @Valid @RequestBody AccountRequest request) {

        return service.create(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}