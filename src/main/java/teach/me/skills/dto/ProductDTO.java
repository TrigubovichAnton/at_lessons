package teach.me.skills.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.File;

@Getter
@Setter
public class ProductDTO {

    private String productName,
            productDescription,
            productPrice,
            productButtonText = "Add to cart";
    private File image;

    public ProductDTO(String productName, String productDescription, String productPrice) {
        this.productName = productName;
        this.productDescription = productDescription;
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName + "12331";
    }
}
