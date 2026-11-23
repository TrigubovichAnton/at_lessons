package teach.me.skills.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class ProductsPage extends BasePage {

private By title = By.className("title");
private By firstItemName = By.className("inventory_item_name");
private By firstItemPrice = By.className("inventory_item_price");
private By firstAddToCartButton = By.xpath("(//button[contains(@id,'add-to-cart')])[1]");
private By cartBadge = By.className("shopping_cart_badge");
private By cartLink = By.className("shopping_cart_link");

public ProductsPage(WebDriver driver) {
    super(driver);
}

@Step("Проверяем, что заголовок страницы Products отображается")
public boolean isTitleDisplayed() {
    return driver.findElement(title).isDisplayed();
}

@Step("Получаем название первого товара")
public String getFirstItemName() {
    return driver.findElement(firstItemName).getText();
}

@Step("Получаем цену первого товара")
public String getFirstItemPrice() {
    return driver.findElements(firstItemPrice).get(0).getText();
}

@Step("Добавляем первый товар в корзину")
public void addFirstItemToCart() {
    driver.findElement(firstAddToCartButton).click();
}

@Step("Получаем число товаров на значке корзины")
public String getCartBadgeCount() {
    return driver.findElement(cartBadge).getText();
}

@Step("Переходим в корзину")
public void openCart() {
    driver.findElement(cartLink).click();
}
}

//    private By headerLabel = By.className("header_label");
//
//    public ProductsPage(WebDriver driver) {
//        super(driver);
//    }
//
//    public boolean isHeaderLabelDisplayed() {
//        return driver.findElement(headerLabel).isDisplayed();
//    }
//
//    public void selectFilterHighestToLowPrices() {
//        WebElement dropDownElement = driver.findElement(By.className("product_sort_container"));
//        Select options = new Select(dropDownElement);
//        options.selectByValue("hilo");
//    }
//
//    public void assertHighToLowPriceFilter() {
//        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
//        String firstElementPrice = prices.get(0).getText();
//        String secondElementPrice = prices.get(1).getText();
//
//        firstElementPrice = firstElementPrice.replace("$", "");
//        secondElementPrice = secondElementPrice.replace("$", "");
//
//        double firstElementPriceInDouble = Double.valueOf(firstElementPrice);
//        double secondElementPriceInDouble = Double.valueOf(secondElementPrice);
//
//        Assert.assertTrue(firstElementPriceInDouble > secondElementPriceInDouble,
//                "Цена первого товара должна быть больше цены второго");
//    }
//}