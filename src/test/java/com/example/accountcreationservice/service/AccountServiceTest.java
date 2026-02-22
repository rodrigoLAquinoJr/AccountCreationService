package com.example.accountcreationservice.service;

import com.example.accountcreationservice.dto.AccountRequest;
import com.example.accountcreationservice.dto.AccountResponse;
import com.example.accountcreationservice.dto.AccountCreationResponse;
import com.example.accountcreationservice.exception.ResourceNotFoundException;
import com.example.accountcreationservice.model.Account;
import com.example.accountcreationservice.model.AccountType;
import com.example.accountcreationservice.repository.AccountRepository;
import com.example.accountcreationservice.service.impl.AccountServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository repository;

    @InjectMocks
    private AccountServiceImpl service;

    private Account account;

    @BeforeEach
    void setup() {
        account = Account.builder()
                .id(1L)
                .customerName("John")
                .customerMobile("9999999999")
                .customerEmail("john@test.com")
                .accountType(AccountType.SAVINGS)
                .build();
    }

    @Test
    void shouldCreateAccount() {

        AccountRequest request = new AccountRequest();
        request.setCustomerName("John");
        request.setCustomerMobile("9999999999");
        request.setCustomerEmail("john@test.com");
        request.setAccountType(AccountType.SAVINGS);

        when(repository.save(any(Account.class))).thenReturn(account);

        AccountCreationResponse response = service.create(request);

        assertThat(response.customerNumber()).isEqualTo(1L);
        assertThat(response.transactionStatusCode()).isEqualTo("200");
        assertThat(response.transactionStatusDescription()).isEqualTo("Customer account created");
        verify(repository, times(1)).save(any(Account.class));
    }

    @Test
    void shouldReturnAccountById() {

        when(repository.findById(1L)).thenReturn(Optional.of(account));

        AccountResponse response = service.getById(1L);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getCustomerName()).isEqualTo("John");
    }

    @Test
    void shouldThrowExceptionWhenAccountNotFound() {

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Account not found");
    }

    @Test
    void shouldReturnAllAccounts() {

        when(repository.findAll()).thenReturn(List.of(account));

        List<AccountResponse> response = service.getAll();

        assertThat(response).hasSize(1);
        assertThat(response.get(0).getCustomerName()).isEqualTo("John");
    }
}