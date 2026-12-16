package teach.me.skills.pages.homework19;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import teach.me.skills.pages.BasePage;

public class CartPage extends BasePage {

    private By backpackName = By.className("inventory_item_name");
    private By removeButton = By.id("remove-sauce-labs-backpack");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isBackpackDisplayed() {
        return !driver.findElements(backpackName).isEmpty();
    }

    public void removeBackpack() {
        click(removeButton);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

}
