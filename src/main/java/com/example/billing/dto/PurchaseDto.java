package com.example.billing.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class PurchaseDto {


    @NotBlank(message = "Product code is required")
    private String code;

    @Min(value = 1, message = "Purchase quantity must be greater than 0")
    private int purchaseQuantity;

    @Positive(message = "Purchase price must be positive")
    private double purchasePrice;

    @Positive(message = "Selling price must be positive")
    private double sellPrice;

    @Positive(message = "Bill number must be positive")
    private int billNo;


}
