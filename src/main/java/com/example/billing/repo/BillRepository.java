package com.example.billing.repo;


import com.example.billing.entity.Bill;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BillRepository
        extends MongoRepository<Bill,String> {

    Optional<Bill> findTopByOrderByBillNoDesc();

    List<Bill> findByCreatedOnBetween(LocalDateTime start, LocalDateTime end);
    Optional<Bill> findByBillNo(long billNo);
}