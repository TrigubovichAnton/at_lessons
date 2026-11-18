package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPage extends BasePage {

    private final By HEADER_LABEL = By.cssSelector(".header_label");
    private final By SORT_DROPDOWN = By.cssSelector(".product_sort_container");
    private final By PRODUCT_PRICES = By.cssSelector(".inventory_item_price");
    private final By CART_BUTTON = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

    public void sortProductsByPriceHighToLow() {
        Select sortDropdown = new Select(driver.findElement(SORT_DROPDOWN));
        sortDropdown.selectByValue("hilo");
    }

    public double getProductPrice(int index) {
        List<WebElement> prices = driver.findElements(PRODUCT_PRICES);
        String priceText = prices.get(index).getText().replace("$", "");
        return Double.parseDouble(priceText);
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
