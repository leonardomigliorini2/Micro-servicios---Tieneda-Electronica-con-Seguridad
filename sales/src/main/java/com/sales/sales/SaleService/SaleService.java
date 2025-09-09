package com.sales.sales.SaleService;

import com.sales.sales.Entity.Sale;
import com.sales.sales.Entity.ShoppingCard;
import com.sales.sales.RepositorySales.ApiShoppingCard;
import com.sales.sales.RepositorySales.RepositorySale;
import com.sales.sales.SalesExceptions.SaleExceptions;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;

@Service
public class SaleService implements ISaleService {
    @Autowired
    private RepositorySale repositorySale;
    @Autowired
    private ApiShoppingCard apiShoppingCard;


    @Override
    public List<Sale> listSale() {
        return this.repositorySale.findAll();
    }

    @Transactional
    @Override
    public Sale createSale(Long idShoppingCard) throws SaleExceptions {
        ShoppingCard shoppingCardExternal = this.apiShoppingCard.getShoppingCard(idShoppingCard);
        if (shoppingCardExternal == null) {
            throw new SaleExceptions("Shopping Card with ID " + idShoppingCard + " is not exist.");
        }
        Sale sale=new Sale();
        sale.setDate(LocalDate.now());
        sale.setIdShoppingCard(idShoppingCard);
        sale.setTotalSale(shoppingCardExternal.getTotalShoppingCard());
        return this.repositorySale.save(sale);

    }

    @Transactional
    @Override
    public Sale upDateSale(Sale sale, Long idSale, Long idShoppingCard) throws SaleExceptions {
        Optional<Sale>exist=this.repositorySale.findById(idSale);
        if (exist.isPresent()){
            ShoppingCard shoppingCardExternal = this.apiShoppingCard.getShoppingCard(idShoppingCard);
            if (shoppingCardExternal==null){
                throw new SaleExceptions("ShoppingCard is not Exist for "+idShoppingCard+" idShoppingCard");
            }else {
                Sale actualSale=this.repositorySale.getById(idSale);
                actualSale.setDate(sale.getDate());
                actualSale.setIdShoppingCard(shoppingCardExternal.getId());
                actualSale.setTotalSale(shoppingCardExternal.getTotalShoppingCard());
           return this.repositorySale.save(actualSale); }
            }else {throw new SaleExceptions("idSale isn´t exist");

        }

    }
    @Override
    public String deleteSale(Long idSale) throws SaleExceptions {
        Optional<Sale> exist = this.repositorySale.findById(idSale);
        if (exist.isPresent()) {
            this.repositorySale.deleteById(idSale);
            return "sale has been deleted.";
        } else {
            throw new SaleExceptions("sale id " + idSale + " is not exist.");
        }
    }

    @Override
    @CircuitBreaker(name ="shoppingcart", fallbackMethod = "fallbackMethodgetShoppingCardById")
    public ShoppingCard getShoppingCardById(Long idShoppingCard) throws SaleExceptions{
        if (idShoppingCard!=null)
        return this.apiShoppingCard.getShoppingCard(idShoppingCard);
        else {throw new SaleExceptions("idShoppingCard is null");}
    }
    public ShoppingCard fallbackMethodgetShoppingCardById(Throwable throwable){
        return new ShoppingCard(9999l,null,null,0);
    }

    public void validation(Sale sale) throws SaleExceptions {
        if (sale.getDate() == null) {
            throw new SaleExceptions("Error, sale must have a date.");
        }
    }
}
