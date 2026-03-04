package com.example.billing.service;


import com.example.billing.dto.ProductDto;
import com.example.billing.entity.Product;
import com.example.billing.entity.Purchase;
import com.example.billing.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService{

    private final ProductRepository repo;

    public String add(ProductDto p){

        if (repo.existsByCode(p.getCode())) {
            return "Product already exists";
        }


        Product product=Product.builder()
                .name(p.getName())
                .code(p.getCode())
                .build();

        repo.save(product);
                return "Product Added Successfully";
    }



    public Product getByCode(String code) {
        return repo.findByCodeIgnoreCase(code)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + code));
    }

    public List<Product> all(){
        return repo.findAll();
    }

    public Product get(String id){
        return repo.findById(id).orElseThrow();
    }

    public Product save(Product p){
        return repo.save(p);
    }
    public Optional<Product> findByCode(String code) {
        return repo.findByCodeIgnoreCase(code);
    }

    public List<Product> findByName(String name){
        return repo.findByNameIgnoreCase(name);
    }




    public List<Product> lowStock(){
        return repo.findByStockQtyLessThan(5);
    }

    public long countLowStock(){
        return repo.findByStockQtyLessThan(5).size();
    }
    public String deleteByCode(String code){

        Optional<Product> p = repo.findByCodeIgnoreCase(code);

        if(p.isEmpty())
            return "Product not found";

        repo.delete(p.get());
        return "Product deleted";
    }

    public double inventoryValue(){

        List<Product> products = repo.findAll();

        double total = 0;

        for(Product p : products){
            total += p.getPurchasePrice() * p.getStockQty();
        }

        return total;
    }
}