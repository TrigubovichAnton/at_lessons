package teach.me.skills.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {

    private By title = By.className("title");
    private By cartItems = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By itemPrice = By.className("inventory_item_price");

    @Override
    public void waitPageOpen() {
    }
    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем, что заголовок страницы Your Cart отображается")
    public boolean isTitleDisplayed() {
        return driver.findElement(title).isDisplayed();
    }

    @Step("Получаем количество товаров в корзине")
    public int getItemsCount() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(cartItems));
        return driver.findElements(cartItems).size();
    }

    @Step("Получаем название товара в корзине")
    public String getItemName() {
        return driver.findElement(itemName).getText();
    }

    @Step("Получаем цену товара в корзине")
    public String getItemPrice() {
        return driver.findElement(itemPrice).getText();
    }
}
//    private By PAGE_TITLE = By.cssSelector(".title");
//    private By CART_ITEM_NAMES = By.cssSelector(".cart_item .inventory_item_name");
//
//    public CartPage(WebDriver driver) {
//        super(driver);
//    }
//
//    public String getTitle() {
//        return driver.findElement(PAGE_TITLE).getText();
//    }
//
//    public List<String> getItemNames() {
//        List<String> names = new ArrayList<>();
//        List<WebElement> elements = driver.findElements(CART_ITEM_NAMES);
//        for (WebElement element : elements) {
//            names.add(element.getText());
//        }
//        return names;
//    }
//}