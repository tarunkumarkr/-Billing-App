package com.example.billing.entity;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Document(collection = "products")
    public class Product {


    @Id
    private String id;
        private String code;
        private String name;
        private double purchasePrice;
        private double sellingPrice;
        private int stockQty;
}

