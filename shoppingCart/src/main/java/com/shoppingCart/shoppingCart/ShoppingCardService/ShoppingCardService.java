package com.shoppingCart.shoppingCart.ShoppingCardService;

import com.shoppingCart.shoppingCart.DtoShoppingCard.DtoProduct;
import com.shoppingCart.shoppingCart.DtoShoppingCard.DtoShoppingCard;
import com.shoppingCart.shoppingCart.Entity.Product;
import com.shoppingCart.shoppingCart.Entity.ShoppingCard;
import com.shoppingCart.shoppingCart.ProductRepository.ProductRepository;
import com.shoppingCart.shoppingCart.ShoppingCardRepository.ApiClientProduct;
import com.shoppingCart.shoppingCart.ShoppingCardRepository.ShoppingCardRepository;
import com.shoppingCart.shoppingCart.ShoppingCartsExceptions.ShoppingCardExceptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ShoppingCardService implements IServiceCardService{

        @Autowired
        private ShoppingCardRepository shoppingCardRepository;
        @Autowired
        private ApiClientProduct apiClientProduct;
        @Autowired
        private ProductRepository productRepository;
        @Override
        public List<ShoppingCard> shoppingCardsList() {
            return shoppingCardRepository.findAll();
        }

    @Transactional
    @Override
    public ShoppingCard createShoppingCard(ShoppingCard shoppingCard) throws ShoppingCardExceptions {
        validation(shoppingCard);

        List<Product> externalProductList = apiClientProduct.getProductList();
        List<Product> localProductList = productRepository.findAll();
        List<Product> shoppingCardProducts = new ArrayList<>(shoppingCard.getListProduct());
        List<Product> finalProductList = new ArrayList<>();

        for (Product shopProduct : shoppingCardProducts) {
            Optional<Product> optionalProduct = externalProductList.stream()
                    .filter(pr -> Objects.equals(pr.getName(), shopProduct.getName())
                            && Objects.equals(pr.getBrand(), shopProduct.getBrand()))
                    .findFirst();

            if (optionalProduct.isPresent()) {
                Product externalProduct = optionalProduct.get();
                Optional<Product> localProductOpt = localProductList.stream()
                        .filter(p -> Objects.equals(p.getName(), externalProduct.getName())
                                && Objects.equals(p.getBrand(), shopProduct.getBrand()))
                        .findFirst();

                Product productToUpdate;
                if (localProductOpt.isPresent()) {
                    productToUpdate = localProductOpt.get();
                    } else {
                    productToUpdate = new Product();
                    productToUpdate.setName(externalProduct.getName());
                    productToUpdate.setBrand(shopProduct.getBrand());
                    productToUpdate.setPrice(externalProduct.getPrice());
                    }


                Optional<Product> existingProduct = finalProductList.stream()
                        .filter(p -> Objects.equals(p.getName(), productToUpdate.getName())
                                && Objects.equals(p.getBrand(), productToUpdate.getBrand()))
                        .findFirst();

                if (existingProduct.isPresent()) {
                    Product existing = existingProduct.get();
                    existing.setAmountProduct(existing.getAmountProduct() + shopProduct.getAmountProduct());
                    existing.setTotalProduct(existing.getTotalProduct() + (productToUpdate.getPrice() * shopProduct.getAmountProduct()));
                } else {
                    productToUpdate.setAmountProduct(shopProduct.getAmountProduct());
                    productToUpdate.setTotalProduct(productToUpdate.getPrice() * shopProduct.getAmountProduct());
                    finalProductList.add(productToUpdate);
                }
            } else {
                throw new ShoppingCardExceptions("the product is not present on External API");
            }
        }

        try {
            finalProductList = productRepository.saveAll(finalProductList);
        } catch (ObjectOptimisticLockingFailureException e) {
            throw new ShoppingCardExceptions("Concurrency error: the product has been modified by another process.", e);
        }

        double totalShoppingCard = finalProductList.stream()
                .mapToDouble(Product::getTotalProduct)
                .sum();

        ShoppingCard newShoppingCard = new ShoppingCard();
        newShoppingCard.setListProduct(finalProductList);
        newShoppingCard.setTotalShoppingCard(totalShoppingCard);

        return this.shoppingCardRepository.save(newShoppingCard);
    }


    @Transactional
        @Override
        public ShoppingCard upDateShoppingCard(ShoppingCard shoppingCard, Long idShoppingCard) throws ShoppingCardExceptions {
            validation(shoppingCard);
            Optional<ShoppingCard> exist = this.shoppingCardRepository.findById(idShoppingCard);

            if (exist.isPresent()) {
                List<Product> externalProductList = apiClientProduct.getProductList();
                List<Product> localProductList = productRepository.findAll();
                List<Product> shoppingCardsProduct = new ArrayList<>(shoppingCard.getListProduct());
                List<Product> finalProductList = new ArrayList<>();

                for (Product shoppingCardProductRequest : shoppingCardsProduct) {
                    Optional<Product> optionalProduct = externalProductList.stream()
                            .filter(pr -> pr.getName().trim().equalsIgnoreCase(shoppingCardProductRequest.getName().trim())
                                    && pr.getBrand().trim().equalsIgnoreCase(shoppingCardProductRequest.getBrand().trim()))
                            .findFirst();

                    if (optionalProduct.isPresent()) {
                        Product externalProduct = optionalProduct.get();

                        Optional<Product> localProductOpt = localProductList.stream()
                                .filter(p -> p.getName().trim().equalsIgnoreCase(externalProduct.getName().trim())
                                        && p.getBrand().trim().equalsIgnoreCase(externalProduct.getBrand().trim()))
                                .findFirst();

                        Product upDateProduct;
                        if (localProductOpt.isPresent()) {
                            upDateProduct = localProductOpt.get();
                        } else {
                            upDateProduct = new Product();
                            upDateProduct.setName(externalProduct.getName());
                            upDateProduct.setPrice(externalProduct.getPrice());
                            upDateProduct.setBrand(externalProduct.getBrand());
                        }

                        upDateProduct.setAmountProduct(shoppingCardProductRequest.getAmountProduct());
                        upDateProduct.setTotalProduct(externalProduct.getPrice() * shoppingCardProductRequest.getAmountProduct());
                        finalProductList.add(upDateProduct);
                    }
                }

                try {
                    finalProductList = productRepository.saveAll(finalProductList);
                } catch (ObjectOptimisticLockingFailureException e) {
                    throw new ShoppingCardExceptions("concurrency error: the product has been modified by another process");
                }

                Double totalShoppingCard = finalProductList.stream()
                        .mapToDouble(Product::getTotalProduct)
                        .sum();

                ShoppingCard upDateShoppingCard = this.shoppingCardRepository.getById(idShoppingCard);
                upDateShoppingCard.setListProduct(finalProductList);
                upDateShoppingCard.setTotalShoppingCard(totalShoppingCard);

                return this.shoppingCardRepository.save(upDateShoppingCard);
            } else {
                throw new ShoppingCardExceptions("id is not exist on database");
            }
        }

        @Override
        public String deleteShoppingCard(Long idShoppingCard) {
            this.shoppingCardRepository.deleteById(idShoppingCard);
            return "the shopping card has been deleted";
        }

        @Override
        public ShoppingCard getShoppingCardById(Long idShoppingCard) {
            return this.shoppingCardRepository.getById(idShoppingCard);
        }
    @Override
    public DtoShoppingCard convertToDtoShoppingCard(ShoppingCard shoppingCard) {
        if (shoppingCard.getListProduct() == null) {
            throw new RuntimeException("Error: list product is empty.");
        }

        List<DtoProduct> dtoProducts = shoppingCard.getListProduct().stream()
                .map(product -> new DtoProduct(
                        product.getId(),  // Corregido
                        product.getName(),
                        product.getBrand(),
                        product.getPrice(),
                        product.getAmountProduct(),
                        product.getTotalProduct(),
                        0L
                ))
                .collect(Collectors.toList());

        return new DtoShoppingCard(
                shoppingCard.getId(),
                dtoProducts,
                shoppingCard.getTotalShoppingCard()
        );
    }


    private void validation(ShoppingCard shoppingCard)throws ShoppingCardExceptions{


        if (shoppingCard.getListProduct()==null|| shoppingCard.getListProduct().isEmpty()){
            throw new ShoppingCardExceptions("Product list is null or is empty");
        }


    }
}

