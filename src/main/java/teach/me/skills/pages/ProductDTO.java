package teach.me.skills.pages;

public class ProductDTO {

    private final String name;
    private final String description;
    private final String price;
    private final boolean imageDisplayed;
    private final String buttonText;

    public ProductDTO(String name, String description, String price,
                      boolean imageDisplayed, String buttonText) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageDisplayed = imageDisplayed;
        this.buttonText = buttonText;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getPrice() {
        return price;
    }

    public boolean isImageDisplayed() {
        return imageDisplayed;
    }

    public String getButtonText() {
        return buttonText;
    }
}
