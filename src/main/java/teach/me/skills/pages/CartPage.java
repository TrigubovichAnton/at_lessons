package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver){
    super(driver);
}
    private By continueshoppingButton = By.id("continue-shopping");

    public ProductsPage clickContinueShopping(){
        driver.findElement(continueshoppingButton).click();
        return new ProductsPage(driver);
    }
}
