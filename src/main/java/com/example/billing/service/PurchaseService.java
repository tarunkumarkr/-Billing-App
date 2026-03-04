package com.example.billing.service;

import com.example.billing.dto.PurchaseDto;
import com.example.billing.entity.Product;
import com.example.billing.entity.Purchase;
import com.example.billing.repo.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {

    private final PurchaseRepository purchaseRepo;
    private final ProductService productService;



    public String purchasePro(PurchaseDto purchaseDto) {


        Product product1;
        try {
            product1 = productService.getByCode(purchaseDto.getCode());
        } catch (Exception e) {
            return "Enter correct product code or add product ";
        }

        // ✅ logic validation
        if (purchaseRepo.existsByBillNoAndCode(
                purchaseDto.getBillNo(),
                purchaseDto.getCode())) {

            return "Duplicate entry";
        }


        // 1️⃣ Find product using code entered by customer
        Product product = productService.getByCode(purchaseDto.getCode());

        // 2️⃣ Update fields
        product.setPurchasePrice(purchaseDto.getPurchasePrice());
        product.setSellingPrice(purchaseDto.getSellPrice());

        // increase stock
        product.setStockQty(
                product.getStockQty() + purchaseDto.getPurchaseQuantity()
        );

        // 3️⃣ Save → Mongo updates existing document
         productService.save(product);


        Purchase purchase=Purchase.builder()
                .billNo(purchaseDto.getBillNo())
                .purchasePrice(purchaseDto.getPurchasePrice())
                .sellPrice(purchaseDto.getSellPrice())
                .purchaseQuantity(purchaseDto.getPurchaseQuantity())
                .code(purchaseDto.getCode())
                .createdOn(LocalDateTime.now())
                .build();


                purchaseRepo.save(purchase);

        return "Qty Added Successfully ";
    }



    public List<Purchase> history(String code){
        return purchaseRepo.findByCode(code);
    }


}