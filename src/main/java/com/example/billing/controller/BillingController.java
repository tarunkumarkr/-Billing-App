package com.example.billing.controller;

import com.example.billing.dto.BillRequest;
import com.example.billing.entity.ApiResponse;
import com.example.billing.entity.Bill;
import com.example.billing.repo.BillRepository;
import com.example.billing.resposeDto.CustomerBillResponse;
import com.example.billing.resposeDto.DashboardResponse;
import com.example.billing.resposeDto.TodaySalesReport;
import com.example.billing.service.BillService;
import com.example.billing.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillService service;

    BillRepository billRepo;
    private final ProductService productService;



    @PostMapping("/v1/createBill")
    public ResponseEntity<ApiResponse<CustomerBillResponse>> createBill(
            @RequestBody BillRequest request){

        CustomerBillResponse bill = service.createBill(request);

        return ResponseEntity.ok(
                ApiResponse.<CustomerBillResponse>builder()
                        .success(true)
                        .message("Bill created")
                        .data(bill)
                        .build()
        );
    }


    @GetMapping("/v1/todaySales")
    public TodaySalesReport todaySales() {
        return service.getTodaySalesReport();
    }

    @GetMapping("/v1/{billNo}")
    public CustomerBillResponse getBill(@PathVariable long billNo){
        return service.getBill(billNo);
    }

    public DashboardResponse dashboard() {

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

        long billCount = bills.size();
        long lowStock =productService.countLowStock();


        return DashboardResponse.builder()
                .todaySales(sales)
                .todayProfit(profit)
                .totalBills(billCount)
                .lowStockItems(lowStock)
                .build();
    }
}