package com.epw.products.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.epw.products.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
