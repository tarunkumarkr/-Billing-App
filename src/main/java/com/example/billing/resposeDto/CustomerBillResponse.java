package com.example.billing.resposeDto;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class CustomerBillResponse {

    private String message;
    private boolean success;   // ✅ MUST EXIST

    private long billNo;
    private double totalAmount;
    private LocalDateTime createdOn;
    private List<CustomerBillItem> items;
}