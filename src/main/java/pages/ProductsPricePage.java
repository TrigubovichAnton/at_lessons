package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPricePage extends BasePage{


    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']");

    public ProductsPricePage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen(){
    }

    public void sortPriceHighLow() {
        WebElement dropdownElement = driver.findElement(sortDropdown);
        Select select = new Select(dropdownElement);
        select.selectByValue("hilo");
    }

    public double getItemPrice(int index) {
        List<WebElement> prices = driver.findElements(itemPrices);
        String priceText = prices.get(index).getText();
        return Double.parseDouble(priceText.replace("$", ""));
    }


}

