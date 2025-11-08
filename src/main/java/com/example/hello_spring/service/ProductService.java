package com.example.hello_spring.service;

import com.example.hello_spring.dto.ProductDTO;
import com.example.hello_spring.model.Product;
import com.example.hello_spring.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Optional<Product> getById(int id) {
      return repository.findById(id);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product createProduct(ProductDTO productDto) {
        Product product = new Product(-1, productDto.getName(), productDto.getPrice());
        return repository.save(product);
    }
}
