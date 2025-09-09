package com.shoppingCart.shoppingCart.ShoppingCardService;




import com.shoppingCart.shoppingCart.DtoShoppingCard.DtoShoppingCard;
import com.shoppingCart.shoppingCart.Entity.ShoppingCard;
import com.shoppingCart.shoppingCart.ShoppingCartsExceptions.ShoppingCardExceptions;

import java.util.List;

public interface IServiceCardService {

    public List<ShoppingCard>shoppingCardsList();
    public ShoppingCard createShoppingCard(ShoppingCard shoppingCard)throws ShoppingCardExceptions;
    public ShoppingCard upDateShoppingCard(ShoppingCard shoppingCard, Long idShoppingCard)throws ShoppingCardExceptions;
    public String deleteShoppingCard(Long id);
    public ShoppingCard getShoppingCardById(Long idShoppingCard);
    public DtoShoppingCard convertToDtoShoppingCard(ShoppingCard shoppingCard);
}
