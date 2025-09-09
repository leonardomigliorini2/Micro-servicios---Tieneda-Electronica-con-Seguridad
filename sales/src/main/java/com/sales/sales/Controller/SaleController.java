package com.sales.sales.Controller;

import com.sales.sales.Entity.Sale;
import com.sales.sales.Entity.ShoppingCard;
import com.sales.sales.SaleService.SaleService;
import com.sales.sales.SalesExceptions.SaleExceptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class SaleController {

    @Autowired
    private SaleService saleService;


    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping(value = "/listSale")
    public List<Sale> listSale() {
        return this.saleService.listSale();
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping("/getShoppingCardById/{idShoppingCard}")
    public ShoppingCard getShoppingCard(@PathVariable Long idShoppingCard)throws SaleExceptions{
        return this.saleService.getShoppingCardById(idShoppingCard);
    }
    @PreAuthorize("hasRole('ROLE_USER')")
   @PostMapping(value = "/createSale/{idShoppingCard}")
    public Sale createSale(@PathVariable Long idShoppingCard)throws SaleExceptions{
       return this.saleService.createSale(idShoppingCard);
            }
   @PreAuthorize("hasRole('ROLE_USER')")
   @PutMapping(value = "/upDateSale/{idSale}/{idShoppingCard}")
    public Sale upDateSale(@RequestBody Sale sale,
                           @PathVariable Long idSale,
                           @PathVariable Long idShoppingCard)throws SaleExceptions{
    return this.saleService.upDateSale(sale,idSale,idShoppingCard);

    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping(value = "/deleteSale/{idSale}")
    public String delete(@PathVariable Long idSale) throws SaleExceptions {
        return this.saleService.deleteSale(idSale);
    }
}
