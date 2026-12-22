package com.pluralsight.northwindtradersspringboot.repositories;

import com.pluralsight.northwindtradersspringboot.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(String category);
    List<Product> findByUnitpriceBetween(BigDecimal min, BigDecimal max);
    List<Product> findByProductname(String name);
}
