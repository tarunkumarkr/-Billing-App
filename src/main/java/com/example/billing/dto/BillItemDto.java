package com.example.billing.dto;

import lombok.Data;

@Data
public class BillItemDto {
    private String code;
    private int quantity;
}