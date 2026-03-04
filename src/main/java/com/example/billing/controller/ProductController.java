package com.example.billing.controller;


import com.example.billing.dto.ProductDto;
import com.example.billing.entity.Product;
import com.example.billing.resposeDto.ProductResponse;
import com.example.billing.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping("/v1/addNewProduct")
    public String add(@RequestBody ProductDto p){
        return service.add(p);
    }

    @GetMapping("/v1/getAllProducts")
    public List<Product> all(){
        return service.all();
    }

    @GetMapping("/v1/byCode")
    public Optional<Product> findByCode(String code){
        return service.findByCode(code);
    }


    @GetMapping("/v1/name/{name}")
    public ResponseEntity<?> findByName(@PathVariable String name) {

        List<Product> products = service.findByName(name);

        if (products.isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Product not found");
        }

        List<ProductResponse> response =
                products.stream()
                        .map(p -> ProductResponse.builder()
                                .name(p.getName())
                                .code(p.getCode())
                                .stockQty(p.getStockQty())
                                .sellingPrice(p.getSellingPrice())
                                .purchasePrice(p.getPurchasePrice()) // ✅ added
                                .build())
                        .toList();

        return ResponseEntity.ok(response);
    }


    @GetMapping("/v1/lowStock")
    public List<Product> lowStock(){
        return service.lowStock();
    }
    @DeleteMapping("/v1/{code}")
    public String delete(@PathVariable String code){
        return service.deleteByCode(code);
    }
    @GetMapping("/v1/inventoryValue")
    public double inventoryValue(){
        return service.inventoryValue();
    }
}