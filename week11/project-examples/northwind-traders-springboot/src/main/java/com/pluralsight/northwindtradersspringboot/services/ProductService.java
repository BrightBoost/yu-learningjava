package com.pluralsight.northwindtradersspringboot.services;

import com.pluralsight.northwindtradersspringboot.models.Product;
import com.pluralsight.northwindtradersspringboot.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
