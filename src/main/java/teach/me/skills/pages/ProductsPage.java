package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private By HEADER_LABEL = By.cssSelector(".header_label");
    public By SORT_CONTAINER = By.className("product_sort_container");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

}