package com.example.accountcreationservice.controller;

import com.example.accountcreationservice.dto.AccountResponse;
import com.example.accountcreationservice.dto.AccountCreationResponse;
import com.example.accountcreationservice.model.AccountType;
import com.example.accountcreationservice.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateAccount() throws Exception {

        AccountResponse response = AccountResponse.builder()
                .id(1L)
                .customerName("John")
                .customerMobile("9999999999")
                .customerEmail("john@test.com")
                .address1("test")
                .accountType(AccountType.SAVINGS)
                .build();

        Mockito.when(service.create(Mockito.any())).thenReturn(new AccountCreationResponse(
                        1L,
                        "200",
                        "Customer account created"
                ));

        String request = """
                {
                  "customerName": "John",
                  "customerMobile": "9999999999",
                  "customerEmail": "john@test.com",
                  "address1": "test address",
                  "accountType": "SAVINGS"
                }
                """;

        mockMvc.perform(post("/api/v1/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerNumber").value(1))
                .andExpect(jsonPath("$.transactionStatusCode").value("200"));
    }

    @Test
    void shouldReturnAccountById() throws Exception {

        AccountResponse response = AccountResponse.builder()
                .id(1L)
                .customerName("John")
                .accountType(AccountType.SAVINGS)
                .build();

        Mockito.when(service.getById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/accounts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerName").value("John"));
    }

    @Test
    void shouldReturnValidationError() throws Exception {

        String invalidRequest = """
                {
                  "customerName": "",
                  "customerMobile": "",
                  "customerEmail": "invalid",
                  "accountType": null
                }
                """;

        mockMvc.perform(post("/api/v1/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnAllAccounts() throws Exception {

        AccountResponse response = AccountResponse.builder()
                .id(1L)
                .customerName("John")
                .accountType(AccountType.SAVINGS)
                .build();

        Mockito.when(service.getAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].customerName").value("John"));
    }
}