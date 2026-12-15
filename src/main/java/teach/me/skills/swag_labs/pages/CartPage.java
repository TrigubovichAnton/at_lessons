package teach.me.skills.swag_labs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private final By PAGE_TITLE = By.className("title");
    private final By CART_ITEMS = By.className("cart_item");
    private final By PRODUCT_NAME = By.className("inventory_item_name");
    private final By PRODUCT_DESCRIPTION = By.className("inventory_item_desc");
    private final By PRODUCT_PRICE = By.className("inventory_item_price");
    private final By PRODUCT_QUANTITY = By.className("cart_quantity");
    private final By CART_BADGE = By.className("shopping_cart_badge");
    private final By REMOVE_BIKE_LIGHT_BUTTON = By.id("remove-sauce-labs-bike-light");

    @Override
    public void waitPageOpen(){
    }

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartPageDisplayed() {
        return driver.findElement(PAGE_TITLE).getText().equals("Your Cart");
    }

    public int getCartItemsCount() {
        return driver.findElements(CART_ITEMS).size();
    }

    public int getCartBadgeCount() {
        return Integer.parseInt(driver.findElement(CART_BADGE).getText());
    }

    public List<String> getProductNames() {
        List<String> productNames = new ArrayList<>();
        for (WebElement cartItem : driver.findElements(CART_ITEMS)) {
            productNames.add(cartItem.findElement(PRODUCT_NAME).getText());
        }
        return productNames;
    }

    public String getProductDescription(String productName) {
        return findCartItemByProductName(productName).findElement(PRODUCT_DESCRIPTION).getText();
    }

    public String getProductPrice(String productName) {
        return findCartItemByProductName(productName).findElement(PRODUCT_PRICE).getText();
    }

    public String getProductQuantity(String productName) {
        return findCartItemByProductName(productName).findElement(PRODUCT_QUANTITY).getText();
    }

    public boolean isRemoveButtonDisplayed(String productName) {
        return findCartItemByProductName(productName).findElement(By.tagName("button")).isDisplayed();
    }

    private WebElement findCartItemByProductName(String productName) {
        for (WebElement cartItem : driver.findElements(CART_ITEMS)) {
            if (cartItem.findElement(PRODUCT_NAME).getText().equals(productName)) {
                return cartItem;
            }
        }
        throw new NoSuchElementException("Product not found in cart: " + productName);
    }

    public void clickRemoveShoppingButton() {
        driver.findElement(REMOVE_BIKE_LIGHT_BUTTON).click();
    }
}

