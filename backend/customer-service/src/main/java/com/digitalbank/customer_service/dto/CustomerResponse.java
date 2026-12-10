package com.digitalbank.customer_service.dto;

import lombok.Data;

@Data
public class CustomerResponse {

    private Long id;
    private String customerNumber;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String accountType;
    private Double accountBalance;
    private String status;
}