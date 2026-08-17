package com.example.ss15bai1.service;

import com.example.ss15bai1.dto.ProductDTO;
import com.example.ss15bai1.entity.Product;
import com.example.ss15bai1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với id: " + id));
    }

    public Product createProduct(ProductDTO dto) {
        Product product = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .size(dto.getSize())
                .toppings(dto.getToppings())
                .build();
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, ProductDTO dto) {
        Product existing = getProductById(id);
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setSize(dto.getSize());
        existing.setToppings(dto.getToppings());
        return productRepository.save(existing);
    }

    public void deleteProduct(Long id) {
        Product existing = getProductById(id);
        productRepository.delete(existing);
    }
}