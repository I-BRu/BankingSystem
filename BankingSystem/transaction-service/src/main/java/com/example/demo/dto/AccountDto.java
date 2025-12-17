package com.example.demo.dto;

import lombok.Data;

@Data
public class AccountDto {
    private String id;
    private String accountNumber;
    private String holderName;
    private Double balance;
    private String status;
}
