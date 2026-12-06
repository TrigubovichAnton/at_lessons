package teach.me.skills.pages;


import lombok.*;

import java.io.File;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Data

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {

    private String productName,
            productDescription,
            productPrice;

    @Builder.Default
    private String productButtonText = "Add to cart";

    private File image;
}

