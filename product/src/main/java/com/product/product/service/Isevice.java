package com.product.product.service;

import com.product.product.entity.product;
import com.product.product.exceptionsProduct.exceptionsProducts;

import java.util.List;

public interface Isevice {
    public List<product>products();
    public product creatProduct(product prod) throws exceptionsProducts;
    public product upDateProduct(Long id,product prod) throws exceptionsProducts;
    public String deleteProduct(Long id)throws exceptionsProducts;
    public void validation(product prod) throws exceptionsProducts;
}
