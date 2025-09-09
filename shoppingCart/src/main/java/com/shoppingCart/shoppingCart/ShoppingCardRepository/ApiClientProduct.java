package com.shoppingCart.shoppingCart.ShoppingCardRepository;


import com.shoppingCart.shoppingCart.Entity.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;

@FeignClient(name = "product", url = "localhost:8081")
public interface ApiClientProduct {
    @GetMapping(value = "/productList")
    public List<Product>getProductList();

}
