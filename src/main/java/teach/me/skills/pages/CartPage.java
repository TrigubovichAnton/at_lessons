package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private By PAGE_TITLE = By.cssSelector(".title");
    private By CART_ITEM_NAMES = By.cssSelector(".cart_item .inventory_item_name");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return driver.findElement(PAGE_TITLE).getText();
    }

    public List<String> getItemNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> elements = driver.findElements(CART_ITEM_NAMES);
        for (WebElement element : elements) {
            names.add(element.getText());
        }
        return names;
    }
}