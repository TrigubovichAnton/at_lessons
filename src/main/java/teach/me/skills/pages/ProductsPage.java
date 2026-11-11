package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By HEADER_LABEL = By.cssSelector(".header_label");
    private final By CART_BUTTON = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

    public void addProductToCartByProductName(String productName) {
        By addButton = By.xpath("//div[contains(@class,'inventory_item')][.//*[contains(@class,'inventory_item_name') and normalize-space(.)='"
                + productName + "']]//button[contains(@id,'add-to-cart')]");
        driver.findElement(addButton).click();
    }

    public CartPage openCart() {
        driver.findElement(CART_BUTTON).click();
        return new CartPage(driver);
    }
}
