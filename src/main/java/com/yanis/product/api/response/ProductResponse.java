package com.yanis.product.api.response;

public class ProductResponse{

    private final long id ;
    private  final String name ;


    public ProductResponse(long id ,String name){
        this.id = id ;
         this.name= name ;

    }

// i did not find it in the pdf but we need it to show the result in postman
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
