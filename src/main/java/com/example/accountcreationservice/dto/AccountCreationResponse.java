package com.example.accountcreationservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AccountCreationResponse(

        @JsonProperty("customerNumber")
        Long customerNumber,

        @JsonProperty("transactionStatusCode")
        String transactionStatusCode,

        @JsonProperty("transactionStatusDescription")
        String transactionStatusDescription

) {}