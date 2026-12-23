package com.yanis.product.support;

import com.yanis.product.support.exception.ProductNotFoundException;

import java.util.function.Supplier;

public class ProductExceptionSupplier {


    public static Supplier<ProductNotFoundException> productNotFound(long id){
        return () -> new ProductNotFoundException(id);
    }
}
