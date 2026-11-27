package teach.me.skills.DTO;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class ProductDTO {

    private String productName;
    private String productDescription;
    private String productPrice;
    private String productButtonText;

    public ProductDTO(String productName,
                      String productDescription,
                      String productPrice,
                      String productButtonText) {
        this.productName = productName;
        this.productDescription = productDescription;
        this.productPrice = productPrice;
        this.productButtonText = productButtonText;
    }
}
