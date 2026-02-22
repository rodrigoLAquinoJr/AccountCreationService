package com.example.accountcreationservice.model;

import com.example.accountcreationservice.model.AccountType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String customerName;

    @Column(length = 20, nullable = false)
    private String customerMobile;

    @Column(length = 50, nullable = false)
    private String customerEmail;

    @Column(length = 100)
    private String address1;

    @Column(length = 100)
    private String address2;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;
}