package com.yanis.product.support.exception;

public class ProductNotFoundException extends RuntimeException{

    public ProductNotFoundException(long id) {
        super(String.format("product with %d not found", id));
    }
}
