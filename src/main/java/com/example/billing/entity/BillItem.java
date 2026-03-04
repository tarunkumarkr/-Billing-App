package com.example.billing.entity;


import lombok.*;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BillItem {

    private String code;
    private String productName;
    private int quantity;
    private double price;
    private double profit;
    private double total;

}