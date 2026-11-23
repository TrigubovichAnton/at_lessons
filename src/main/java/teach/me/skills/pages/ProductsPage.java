package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class ProductsPage extends BasePage {

    private By headerLabel = By.className("header_label");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(headerLabel).isDisplayed();
    }

    public void selectFilterHighestToLowPrices() {
        WebElement dropDownElement = driver.findElement(By.className("product_sort_container"));
        Select options = new Select(dropDownElement);
        options.selectByValue("hilo");
    }

    public void assertHighToLowPriceFilter() {
        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
        String firstElementPrice = prices.get(0).getText();
        String secondElementPrice = prices.get(1).getText();

        firstElementPrice = firstElementPrice.replace("$", "");
        secondElementPrice = secondElementPrice.replace("$", "");

        double firstElementPriceInDouble = Double.valueOf(firstElementPrice);
        double secondElementPriceInDouble = Double.valueOf(secondElementPrice);

        Assert.assertTrue(firstElementPriceInDouble > secondElementPriceInDouble,
                "Цена первого товара должна быть больше цены второго");
    }
}