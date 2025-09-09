package com.shoppingCart.shoppingCart.ProductRepository;

import com.shoppingCart.shoppingCart.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
