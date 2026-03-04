package com.example.billing.repo;

import com.example.billing.entity.Product;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository
        extends MongoRepository<Product,String> {
    Optional<Product> findByCodeIgnoreCase(String code);


    List<Product> findByStockQtyLessThan(int qty);
    boolean existsByCode(String code);
    List<Product> findByNameIgnoreCase(String name);}
