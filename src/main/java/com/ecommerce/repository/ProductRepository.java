package com.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommerce.model.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Custom query method for filtering by name
    List<Product> findByNameContainingIgnoreCase(String name);

    // JPQL query to find products with low stock (Step 3 Requirement)
    @Query("SELECT p FROM Product p WHERE p.stock < :threshold")
    List<Product> findLowStock(@Param("threshold") Integer threshold);
}