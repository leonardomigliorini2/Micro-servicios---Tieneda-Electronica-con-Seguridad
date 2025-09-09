package com.product.product.service;

import com.product.product.entity.product;
import com.product.product.exceptionsProduct.exceptionsProducts;
import com.product.product.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class productService implements Isevice {

    @Autowired
    private productRepository productrepository;
    @Override
    public List<product> products() {
        return this.productrepository.findAll();
    }

    @Override
    public product creatProduct(product prod)throws exceptionsProducts {
        validation(prod);
        product produc=new product();
        produc.setName(prod.getName());
        produc.setBrand(prod.getBrand());
        produc.setPrice(prod.getPrice());
        return this.productrepository.save(produc);
    }

    @Override
    public product upDateProduct(Long id,product prod)throws exceptionsProducts {
        validation(prod);
        Optional<product>IsPresent=this.productrepository.findById(id);
        if (IsPresent != null) {
            product produc=this.productrepository.getById(id);
            produc.setName(prod.getName());
            produc.setBrand(prod.getBrand());
            produc.setPrice(prod.getPrice());
            return this.productrepository.save(prod);
        }else {throw new exceptionsProducts("id isn`t exist on data base");}
        }

    @Override
    public String deleteProduct(Long id)throws exceptionsProducts {
        Optional<product>IsPresent=this.productrepository.findById(id);
        if (IsPresent != null) {
        productrepository.deleteById(id);
        }else {throw new exceptionsProducts("id isn`t exist on data base");}
        return "product have been deleted from data base";
    }

    @Override
    public void validation(product prod) throws exceptionsProducts {
        if (prod.getName() == null || prod.getName().isEmpty()) {
            throw new exceptionsProducts("product name is empty or is null");
        };
        if (prod.getBrand() == null|| prod.getBrand().isEmpty()) {
            throw new exceptionsProducts("product brand is empty or id null");
        }
        if (prod.getPrice() == null || prod.getPrice().isNaN()) {
            throw new exceptionsProducts("product price is null or is not a number");
        }
    }


}
