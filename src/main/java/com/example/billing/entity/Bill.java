package com.example.billing.entity;


import lombok.Data;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;



@Document(collection = "bills")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Bill {

    @Id
    private String id;

    private long billNo;

    private double totalAmount;

    private LocalDateTime createdOn;

    private double totalProfit;   // ✅ NEW FIELD

    private List<BillItem> items;   // ✅ embedded items
}
