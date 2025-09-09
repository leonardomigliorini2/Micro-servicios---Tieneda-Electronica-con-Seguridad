package com.shoppingCart.shoppingCart.DtoShoppingCard;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class DtoShoppingCard {
    private Long id;
    private List<DtoProduct> listProduct;
    private Double totalShoppingCard;
}
