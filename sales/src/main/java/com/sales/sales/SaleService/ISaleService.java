package com.sales.sales.SaleService;

import com.sales.sales.Entity.Sale;
import com.sales.sales.Entity.ShoppingCard;
import com.sales.sales.SalesExceptions.SaleExceptions;

import java.util.List;

public interface ISaleService {
    public List<Sale> listSale() ;
    public Sale createSale(Long idShoppingCard) throws SaleExceptions ;
    public Sale upDateSale(Sale sale, Long idSale, Long idShoppingCard) throws SaleExceptions;
    public String deleteSale(Long idSale) throws SaleExceptions;
    public ShoppingCard getShoppingCardById(Long idShoppingCard)throws SaleExceptions;
}
