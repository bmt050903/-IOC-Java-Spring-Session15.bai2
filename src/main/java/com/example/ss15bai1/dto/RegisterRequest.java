package com.example.ss15bai1.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String phone;
    private String role; // Có thể để trống, mặc định sẽ là ROLE_USER
}