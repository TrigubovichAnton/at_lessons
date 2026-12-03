package org.example.bug.bug.dto;

import lombok.Data;

@Data
public class ProductDTO {
  String username,
    password ,
    productName ,
    description ,
    price ,
    productButtonText = "Add to cart" ;

    public ProductDTO(String username, String password, String productName, String description, String price) {
        this.username = username;
        this.password = password;
        this.productName = productName;
        this.description = description;
        this.price = price;
    }
}
