package com.example.billing.dto;


import lombok.Data;

import java.util.List;

@Data
public class BillRequest {

    private List<BillItemDto> items;
}