package com.example.billing.service;

import com.example.billing.dto.BillItemDto;
import com.example.billing.dto.BillRequest;
import com.example.billing.entity.Bill;
import com.example.billing.entity.BillItem;
import com.example.billing.entity.Product;
import com.example.billing.repo.BillRepository;
import com.example.billing.resposeDto.CustomerBillItem;
import com.example.billing.resposeDto.CustomerBillResponse;
import com.example.billing.resposeDto.TodaySalesReport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BillService {

    private final BillRepository billRepo;
    private final ProductService productService;

    public CustomerBillResponse createBill(BillRequest request) {

        // ================================
        // ✅ Validate Request
        // ================================
        if (request.getItems() == null || request.getItems().isEmpty()) {
            return CustomerBillResponse.builder()
                    .success(false)
                    .message("No items added to bill")
                    .build();
        }

        List<BillItem> billItems = new ArrayList<>();
        List<CustomerBillItem> responseItems = new ArrayList<>();

        double grandTotal = 0;
        double totalProfit = 0;

        // ================================
        // ✅ STEP 1 — FETCH PRODUCTS ONCE
        // ================================
        Map<String, Product> productMap = new HashMap<>();

        for (BillItemDto dto : request.getItems()) {

            Optional<Product> optional =
                    productService.findByCode(dto.getCode());

            if (optional.isEmpty()) {
                return CustomerBillResponse.builder()
                        .success(false)
                        .message("Invalid product code: " + dto.getCode())
                        .build();
            }

            productMap.put(dto.getCode(), optional.get());
        }

        // ================================
        // ✅ STEP 2 — VALIDATE STOCK
        // ================================
        for (BillItemDto dto : request.getItems()) {

            Product product = productMap.get(dto.getCode());

            if (product.getStockQty() < dto.getQuantity()) {
                return CustomerBillResponse.builder()
                        .success(false)
                        .message("Insufficient stock for " + product.getName())
                        .build();
            }
        }

        // ================================
        // ✅ STEP 3 — PROCESS BILL
        // ================================
        for (BillItemDto dto : request.getItems()) {

            Product product = productMap.get(dto.getCode());

            // reduce stock
            product.setStockQty(
                    product.getStockQty() - dto.getQuantity()
            );
            productService.save(product);

            double sellingPrice = product.getSellingPrice();
            double purchasePrice = product.getPurchasePrice();

            double itemTotal = sellingPrice * dto.getQuantity();
            double itemProfit =
                    (sellingPrice - purchasePrice) * dto.getQuantity();

            grandTotal += itemTotal;
            totalProfit += itemProfit;

            // internal bill item (profit stored)
            billItems.add(
                    BillItem.builder()
                            .code(product.getCode())
                            .productName(product.getName())
                            .quantity(dto.getQuantity())
                            .price(sellingPrice)
                            .total(itemTotal)
                            .profit(itemProfit)
                            .build()
            );

            // customer visible item
            responseItems.add(
                    CustomerBillItem.builder()
                            .productName(product.getName())
                            .quantity(dto.getQuantity())
                            .price(sellingPrice)
                            .total(itemTotal)
                            .build()
            );
        }

        // ================================
        // ✅ STEP 4 — SAVE BILL
        // ================================
        Bill bill = Bill.builder()
                .billNo(generateBillNo())
                .items(billItems)
                .totalAmount(grandTotal)
                .totalProfit(totalProfit) // internal only
                .createdOn(LocalDateTime.now())
                .build();

        billRepo.save(bill);

        // ================================
        // ✅ STEP 5 — CUSTOMER RESPONSE
        // ================================
        return CustomerBillResponse.builder()
                .success(true)
                .message("Bill Created Successfully")
                .billNo(bill.getBillNo())
                .totalAmount(bill.getTotalAmount())
                .createdOn(bill.getCreatedOn())
                .items(responseItems)
                .build();
    }

    // ================================
    // ✅ AUTO BILL NUMBER GENERATOR
    // ================================
    private synchronized long generateBillNo() {

        return billRepo.findTopByOrderByBillNoDesc()
                .map(b -> b.getBillNo() + 1)
                .orElse(1L);
    }

    public TodaySalesReport getTodaySalesReport() {

        LocalDateTime start =
                LocalDateTime.now().toLocalDate().atStartOfDay();

        LocalDateTime end = start.plusDays(1);

        List<Bill> bills =
                billRepo.findByCreatedOnBetween(start, end);

        double todaySales = 0;
        double todayProfit = 0;

        for (Bill bill : bills) {
            todaySales += bill.getTotalAmount();
            todayProfit += bill.getTotalProfit();
        }

        double costOfGoodsSold = todaySales - todayProfit;

        return TodaySalesReport.builder()
                .date(start.toLocalDate().toString())
                .todaySales(todaySales)
                .todayProfit(todayProfit)
                .costOfGoodsSold(costOfGoodsSold)
                .build();
    }


    public CustomerBillResponse getBill(long billNo) {

        Bill bill = billRepo.findByBillNo(billNo)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        List<CustomerBillItem> items =
                bill.getItems().stream()
                        .map(i -> CustomerBillItem.builder()
                                .productName(i.getProductName())
                                .quantity(i.getQuantity())
                                .price(i.getPrice())
                                .total(i.getTotal())
                                .build())
                        .toList();

        return CustomerBillResponse.builder()
                .success(true)
                .billNo(bill.getBillNo())
                .totalAmount(bill.getTotalAmount())
                .createdOn(bill.getCreatedOn())
                .items(items)
                .build();
    }
}