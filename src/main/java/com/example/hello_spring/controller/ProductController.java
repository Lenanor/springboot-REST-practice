package com.example.hello_spring.controller;


import com.example.hello_spring.dto.ProductDTO;
import com.example.hello_spring.model.Product;
import com.example.hello_spring.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductDTO> getAll() {
        return service.getAll().stream()
                .map(ProductDTO::new)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable int id) {
        return service.getById(id)
                .map(p -> ResponseEntity.ok(new ProductDTO(p)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/filter")
    public List<ProductDTO> filterProducts(
        @RequestParam(required = false) Integer id,
        @RequestParam(required = false) String name
    ) {
        List<Product> products = service.getAll();

        if(name != null) {
            products = products.stream()
                    .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                    .toList();
        }

        if(id != null) {
            products = products.stream()
                    .filter(p -> p.getId() == id)
                    .toList();
        }

        return products.stream()
                .map(ProductDTO::new)
                .toList();
    }

    @PostMapping("/product")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody @Valid ProductDTO productDto) {
        Product addedProduct = service.createProduct(productDto);

        return ResponseEntity.status(201).body(new ProductDTO(addedProduct));
    }
}
