package com.example.billing.resposeDto;


import lombok.*;

@Data
@Builder
public class MonthlyReport {
    double totalSales;
    double totalProfit;
}
