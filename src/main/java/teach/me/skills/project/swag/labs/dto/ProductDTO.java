package teach.me.skills.project.swag.labs.dto;

import lombok.*;

import java.io.File;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductDTO {
    private String productName,
            productDescription;

    @Builder.Default
    private String productPrice="12";
    private File image;

}
