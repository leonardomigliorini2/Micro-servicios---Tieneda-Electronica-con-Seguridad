package com.product.product.controller;

import com.product.product.entity.product;
import com.product.product.exceptionsProduct.exceptionsProducts;
import com.product.product.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class controllerProduct {
    @Autowired
    private productService productservice;
    @Value("${server.port}")
    private int serverPort;
    @GetMapping(value = "/productList")
    @PreAuthorize("hasRole('ROLE_USER')")
    public List<product> listproducts(){
        System.out.println("estoy en el puerto"+serverPort);
        return this.productservice.products();
    }
    @PostMapping(value = "/createProduct")@PreAuthorize("hasRole('ROLE_ADMIN')")
    public product createproduct(@RequestBody product prod)throws exceptionsProducts {
       return this.productservice.creatProduct(prod);
    }
    @PutMapping(value = "/upDateProduct/{id}")@PreAuthorize("hasRole('ROLE_ADMIN')")
    public product upDate(@PathVariable Long id, @RequestBody product prod)throws  exceptionsProducts{
       return this.productservice.upDateProduct(id, prod);
    }
    @DeleteMapping(value = "/deleteProduct/{id}")@PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteProduct(@PathVariable Long id)throws exceptionsProducts{
        return this.productservice.deleteProduct(id);
    }

}
