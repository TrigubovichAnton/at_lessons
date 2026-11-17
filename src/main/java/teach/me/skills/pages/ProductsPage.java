package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage extends BasePage {

    private By HEADER_LABEL = By.cssSelector(".header_label");
    private By ADD_TO_CART_BACKPACK = By.id("add-to-cart-sauce-labs-backpack");
    private By REMOVE_BACKPACK = By.id("remove-sauce-labs-backpack");
    private By CART_BADGE = By.cssSelector(".shopping_cart_badge");
    private By CART_LINK = By.cssSelector(".shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

    public void clickAddToCartBackpack() {
        driver.findElement(ADD_TO_CART_BACKPACK).click();
    }

    public boolean isRemoveBackpackButtonDisplayed() {
        return driver.findElement(REMOVE_BACKPACK).isDisplayed();
    }

    public String getCartBadgeCount() {
        return driver.findElement(CART_BADGE).getText();
    }

    public void clickOnCart() {
        driver.findElement(CART_LINK).click();
//        без ожидания падает
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("cart"));
    }
}
