package com.example.ss15bai1.dto;
import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}