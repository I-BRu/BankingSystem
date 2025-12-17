package com.example.demo.dto;



import lombok.Data;

@Data
public class NotificationRequest {
    private String account;
    private String message;
}
