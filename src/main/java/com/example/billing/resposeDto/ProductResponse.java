package com.example.billing.resposeDto;



import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductResponse {

    private String name;
    private String code;
    private int stockQty;

    private double sellingPrice;
    private double purchasePrice;   // ✅ added
}