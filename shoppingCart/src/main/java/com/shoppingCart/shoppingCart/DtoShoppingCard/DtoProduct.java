package com.shoppingCart.shoppingCart.DtoShoppingCard;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class DtoProduct {
    private Long id;
    private String name;
    private String brand;
    private Double price;
    private Integer amountProduct;
    private Double totalProduct;
    private Long version= 0L;


}
