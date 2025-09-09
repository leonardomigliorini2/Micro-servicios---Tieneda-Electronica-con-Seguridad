package com.sales.sales.RepositorySales;



import com.sales.sales.Entity.ShoppingCard;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "shoppingCart")
public interface ApiShoppingCard {
    @GetMapping(value = "/getShoppingCardById/{idShoppingCard}")
    ShoppingCard getShoppingCard(@PathVariable("idShoppingCard") Long idShoppingCard);

}
