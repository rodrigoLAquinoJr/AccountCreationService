package com.example.accountcreationservice.exception;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ErrorResponse(

        @JsonProperty("transactionStatusCode")
        String transactionStatusCode,

        @JsonProperty("transactionStatusDescription")
        String transactionStatusDescription
) {}