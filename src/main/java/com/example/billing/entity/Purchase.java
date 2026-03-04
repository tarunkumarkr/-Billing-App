package com.example.billing.entity;


import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.index.Indexed;
import java.time.LocalDateTime;

@Builder
@Data
@Document(collection="purchases")
public class Purchase {

    @Id
    private String id;


    private String code;
    private int purchaseQuantity;
    private double purchasePrice;
    private double sellPrice;
    @Indexed(unique = true)
    private int billNo;

    @CreatedDate
    @Field("created_on")
    private LocalDateTime createdOn;


}