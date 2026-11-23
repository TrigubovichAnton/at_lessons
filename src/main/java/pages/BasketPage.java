package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasketPage extends BasePage {
    private By ADD_TO_CART = By.id("add-to-cart-sauce-labs-backpack");
    private By BASKET_ICON = By.className("shopping_cart_link");
    private By ITEM_NAME = By.cssSelector(".inventory_item_name");

    public BasketPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen(){
    }

    public void addProduct() {
        driver.findElement(ADD_TO_CART).click();
        driver.findElement(BASKET_ICON).click();

    }

    public boolean itemNameInTheCart() {
        return driver.findElement(ITEM_NAME).isDisplayed();
    }


}
