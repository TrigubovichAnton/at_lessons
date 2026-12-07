package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class ProductsPage extends BasePage{

    public ProductsPage(WebDriver driver){
        super(driver);
    }
    private By addToCartBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartLink = By.className("shopping_cart_link");

    public  void addSauceLabsBackpackToCart(){
        driver.findElement(addToCartBackpackButton).click();
    }

    public boolean isRemovedButtonOfSauceLabsBackpackDisplayed(){
        return driver.findElement(removeBackpackButton).isDisplayed();
    }

    public String getCartBadgeText(){
        return driver.findElement(cartBadge).getText();
    }

    public CartPage goToCartPage(){
        driver.findElement(cartLink).click();
        return new CartPage(driver);
    }
    public void selectFilterHighestToLowPrices(){
        WebElement dropDownElement = driver.findElement(By.className("product_sort_container"));
        Select options = new Select(dropDownElement);
        options.selectByValue("hilo");
    }
    public void assertHighToLowPriceFilter(){
        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
        String firstElementPrice = prices.get(0).getText();
        String secondElementPrice = prices.get(1).getText();

        firstElementPrice = firstElementPrice.replace("$", "");
        secondElementPrice= secondElementPrice.replace("$", "");

        double firstElementPriceInDouble = Double.valueOf(firstElementPrice);
        double secondElementPriceInDouble = Double.valueOf(secondElementPrice);

        Assert.assertTrue(firstElementPriceInDouble>secondElementPriceInDouble, "Цена первого товара должна быть больше цены второго товара");

    }
}
