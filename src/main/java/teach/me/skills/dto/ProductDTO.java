package teach.me.skills.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.File;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private String productName,
            productDescription,
            productPrice,
            productButtonText = "Add to cart";
    private File image;
//
//    public ProductDTO(String productName, String productDescription, String productPrice) {
//        this.productName = productName;
//        this.productDescription = productDescription;
//        this.productPrice = productPrice;
//    }

//    public String getProductName() {
//        return productName + "12331";
//    }
}
