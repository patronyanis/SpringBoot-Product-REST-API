package com.yanis.product.support;

import com.yanis.product.api.request.ProductRequest;
import com.yanis.product.api.response.ProductResponse;
import com.yanis.product.domain.Product;
import org.springframework.stereotype.Component;
import com.yanis.product.api.request.UpdateProductRequest;



@Component
public class ProductMapper {



    public Product toProduct(ProductRequest  productRequest){
        return new Product(productRequest.getName());

    }

    public ProductResponse toProductResponse(Product product){
        return new ProductResponse(product.getId(), product.getName());

    }

    public Product toProduct(Product product,UpdateProductRequest updateProductRequest) {
        product.setName(updateProductRequest.getName());
        return product;
    }




}
