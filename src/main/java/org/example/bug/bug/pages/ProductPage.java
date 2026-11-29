package org.example.bug.bug.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private By Title = By.className("app_logo");
    private By BUTTON_GET_TO_PRODUCTS = By.id("back-to-products");
    private By BACKPACK_ITEM = By.xpath("(//*[@class = 'inventory_item_name ']) [1]");
    private By ADD_TO_CART_BUTTON = By.id("add-to-cart");
    private By CART_BADGE = By.className("shopping_cart_badge");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void clickBackpackItem(){
        driver.findElement(BACKPACK_ITEM).click();
    }
    public void clickAddToCart(){
        driver.findElement(ADD_TO_CART_BUTTON).click();
    }

    public String getHeaderText() {
        return driver.findElement(Title).getText();
    }
    public boolean isBackToProductsButtonDisplayed(){
        return driver.findElement(BUTTON_GET_TO_PRODUCTS).isDisplayed();
    }
    public String getCartBadgeText(){
        return driver.findElement(CART_BADGE).getText();
    }
}
