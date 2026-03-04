package com.example.billing.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {

    @NotNull(message = "there must be product name ")
    private String name;

    @NotNull(message = "there must be product name ")
    private String code;

}
