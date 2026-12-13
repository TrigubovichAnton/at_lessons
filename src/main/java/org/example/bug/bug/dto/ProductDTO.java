package org.example.bug.bug.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
@Data
@Builder
public class ProductDTO {
    private String username,
            password,
            productName,
            productDescription,
            productPrice;
    @Builder.Default
           private String productButtonText ="Add to cart";
}


