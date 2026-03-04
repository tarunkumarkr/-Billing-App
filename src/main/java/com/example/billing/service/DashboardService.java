package com.example.billing.service;



import com.example.billing.entity.Bill;
import com.example.billing.repo.BillRepository;
import com.example.billing.resposeDto.DashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final BillRepository billRepo;
    private final ProductService productService;

    public DashboardResponse getDashboard(){

        LocalDateTime start =
                LocalDate.now().atStartOfDay();

        LocalDateTime end = start.plusDays(1);

        List<Bill> bills =
                billRepo.findByCreatedOnBetween(start,end);

        double sales = 0;
        double profit = 0;

        for(Bill b : bills){
            sales += b.getTotalAmount();
            profit += b.getTotalProfit();
        }

        long lowStock =
                productService.countLowStock();

        return DashboardResponse.builder()
                .todaySales(sales)
                .todayProfit(profit)
                .totalBills(bills.size())
                .lowStockItems(lowStock)
                .build();
    }
}