package com.shoppingCart.shoppingCart.ShoppingCardController;



import com.shoppingCart.shoppingCart.DtoShoppingCard.DtoShoppingCard;
import com.shoppingCart.shoppingCart.Entity.ShoppingCard;
import com.shoppingCart.shoppingCart.ShoppingCardService.ShoppingCardService;
import com.shoppingCart.shoppingCart.ShoppingCartsExceptions.ShoppingCardExceptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ControllerSoppingCard {

    @Autowired
    private ShoppingCardService serviceSoppingCard;
    @Value("${server.port}")
    private int serverport;
    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping("/shoppingCardList")
    public List<ShoppingCard>shoppingCardList(){

        return this.serviceSoppingCard.shoppingCardsList();
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @PostMapping(value = "/createShoppingCard")
    public ShoppingCard createShoppingCard(@RequestBody ShoppingCard shoppingCard)throws ShoppingCardExceptions {
        return this.serviceSoppingCard.createShoppingCard(shoppingCard);
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @PutMapping(value = "/upDateShoppingCard/{idShoppingCrad}")
    public ShoppingCard upDateShoppingCard(@RequestBody ShoppingCard shoppingCard, @PathVariable Long idShoppingCrad)throws ShoppingCardExceptions{
     return this.serviceSoppingCard.upDateShoppingCard(shoppingCard,idShoppingCrad);
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @DeleteMapping(value = "/deleteShoppingCard/{idShoppingCard}")
    public String deleteShoppingCard(@PathVariable Long idShoppingCard){
        return this.serviceSoppingCard.deleteShoppingCard(idShoppingCard);
    }
    @GetMapping(value = "/getShoppingCardById/{idShoppingCard}")
    public ShoppingCard GetShoppingCard(@PathVariable Long idShoppingCard){
        System.out.println("estoy en el puerto "+serverport);
       return this.serviceSoppingCard.getShoppingCardById(idShoppingCard);
    }
    @GetMapping(value = "/getShoppingCard")
    public DtoShoppingCard getShoppingCard(@RequestBody ShoppingCard shoppingCard){
        return this.serviceSoppingCard.convertToDtoShoppingCard(shoppingCard);
    }

}
