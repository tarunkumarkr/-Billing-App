package com.example.billing.resposeDto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TodaySalesReport {

    private String date;
    private double todaySales;
    private double todayProfit;
    private double costOfGoodsSold;
}