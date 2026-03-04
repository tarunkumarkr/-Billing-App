package com.example.billing.controller;

import com.example.billing.dto.PurchaseDto;
import com.example.billing.entity.Purchase;
import com.example.billing.service.PurchaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
@RequiredArgsConstructor
public class PurchaseController {

    private final PurchaseService service;


    @PutMapping("/v1/addStock")
    public String buy(@Valid  @RequestBody PurchaseDto p){
        return service.purchasePro(p);
    }


    @GetMapping("/v1/history")
    public List<Purchase> history(@RequestParam String code){
        return service.history(code);
    }
}