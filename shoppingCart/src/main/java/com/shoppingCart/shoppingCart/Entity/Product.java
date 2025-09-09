package com.shoppingCart.shoppingCart.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name can not be empy")
    private String name;

    @NotBlank(message = "brand can not be empty")
    private String brand;

    @NotNull(message = "price can not be empty or null")
    @Min(value = 0, message = "price can`y be negative")
    private Double price;

    @NotNull(message = "amountProduct can not be empty or null")
    @Min(value = 0, message = "amountProduct can not be negative")
    private Integer amountProduct;
    @NotNull(message = "amountProduct can not be empty or null")
    @Min(value = 0, message = "amountProduct can not be negative")
    private Double totalProduct;
    @Version
    private Long version= 0L;

    }
