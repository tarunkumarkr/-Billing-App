package com.example.billing.resposeDto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerBillItem {

    private String productName;
    private int quantity;
    private double price;
    private double total;
}