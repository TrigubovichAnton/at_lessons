package teach.me.skills.dto;

import java.io.File;

public class ProductDTO {

    public String productName,
            productDescription,
            productPrice,
            productButtonText = "Add to cart";
    public File image;

    public ProductDTO(String productName, String productDescription, String productPrice) {
        this.productName = productName;
        this.productDescription = productDescription;
        this.productPrice = productPrice;
    }

    public ProductDTO(Builder builder) {
        this.productName = builder.productName;
        this.productDescription = builder.productDescription;
        this.productPrice = builder.productPrice;
    }

    public static class Builder {

        private String productName,
                productDescription,
                productPrice;

        public Builder() {
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder productDescription(String productDescription) {
            this.productDescription = productDescription;
            return this;
        }

        public Builder productPrice(String productPrice) {
            this.productPrice = productPrice;
            return this;
        }

        public ProductDTO build() {
            return new ProductDTO(this);
        }
    }
}
