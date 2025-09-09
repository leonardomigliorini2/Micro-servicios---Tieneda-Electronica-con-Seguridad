package com.shoppingCart.shoppingCart.ShoppingCardRepository;

import com.shoppingCart.shoppingCart.Entity.ShoppingCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShoppingCardRepository extends JpaRepository<ShoppingCard,Long> {

}
