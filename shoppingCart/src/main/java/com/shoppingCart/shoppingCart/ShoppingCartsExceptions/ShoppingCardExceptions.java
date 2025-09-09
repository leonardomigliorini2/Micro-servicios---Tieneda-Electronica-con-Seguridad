package com.shoppingCart.shoppingCart.ShoppingCartsExceptions;

public class ShoppingCardExceptions extends Throwable {
    public ShoppingCardExceptions(String message) {
        super(message);
    }


    public ShoppingCardExceptions(String message, Throwable cause) {
        super(message, cause);
    }
}