package teach.me.skills.swag_labs.DTO;

import lombok.*;

import java.io.File;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class ProductDTO {

    private String productName;
    private String productDescription;
    private String productPrice;
    private String productButtonText;
    private File image;


    //public ProductDTO(String productName,//@Builder duplicates this functionality
                      //String productDescription,
                      //String productPrice,
                      //String productButtonText) {
        //this.productName = productName;
        //this.productDescription = productDescription;
        //this.productPrice = productPrice;
        //this.productButtonText = productButtonText;
        //this.image = image;
   // }
}
