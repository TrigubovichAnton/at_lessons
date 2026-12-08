package org.example.bug.bug.project.swag.labs.dto;
import lombok.*;
import lombok.extern.log4j.Log4j2;

import java.io.File;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Data

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Log4j2
public class ProductDTO {

    private String productName,
            productDescription,
            productPrice;

    @Builder.Default
    private String productButtonText ="Add to cart";

    private File image;
}
