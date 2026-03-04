package com.example.billing.repo;

import com.example.billing.entity.Purchase;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseRepository
        extends MongoRepository<Purchase,String> {
    boolean existsByBillNoAndCode(int billNo, String code);



    List<Purchase> findByCode(String code);

}