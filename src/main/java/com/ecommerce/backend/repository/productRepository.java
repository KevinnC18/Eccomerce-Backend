package com.ecommerce.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.backend.model.product;

public interface productRepository extends JpaRepository<product, Long> {
    


}
