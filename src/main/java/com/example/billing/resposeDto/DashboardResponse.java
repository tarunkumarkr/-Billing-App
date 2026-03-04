package com.example.billing.resposeDto;


import lombok.*;

@Data
@Builder
public class DashboardResponse {
    double todaySales;
    double todayProfit;
    long totalBills;
    long lowStockItems;
}