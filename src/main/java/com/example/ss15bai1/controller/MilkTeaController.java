package com.example.ss15bai1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/milktea")
public class MilkTeaController {

    @GetMapping("/menu")
    public ResponseEntity<?> getMenu() {
        List<Map<String, Object>> menu = List.of(
                Map.of("id", 1, "name", "Trà sữa Trân châu Đường đen", "price", 35000),
                Map.of("id", 2, "name", "Trà Ô long Nướng Kem cheese", "price", 42000),
                Map.of("id", 3, "name", "Trà Xanh Nhài Sữa", "price", 30000)
        );
        return ResponseEntity.ok(menu);
    }
}