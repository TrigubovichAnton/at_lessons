package teach.me.skills.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import teach.me.skills.pages.ProductDTO;


import java.time.Duration;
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

    @Override
    public void waitPageOpen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(title));
    }

    @Step("Проверяем, что заголовок страницы отображается")
    public boolean isHeaderLabelDisplayed() {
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

    public void verify(ProductDTO productDTO) {
        List<WebElement> products = driver.findElements(By.className("inventory_item"));

        WebElement foundProduct = products.stream()
                .filter(webElement -> webElement
                        .findElement(By.className("inventory_item_name"))
                        .getText()
                        .equals(productDTO.getName()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "Не найден продукт с таким именем: " + productDTO.getName()));

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(
                foundProduct.findElement(By.className("inventory_item_name")).getText(),
                productDTO.getName(), "Название продукта должно быть верным.");
        softAssert.assertEquals(
                foundProduct.findElement(By.className("inventory_item_desc")).getText(),
                productDTO.getDescription(), "Описание продукта должно быть верным.");
        softAssert.assertEquals(
                foundProduct.findElement(By.className("inventory_item_price")).getText(),
                productDTO.getPrice(), "Цена продукта должна быть верной.");
        softAssert.assertTrue(
                foundProduct.findElement(By.tagName("img")).isDisplayed(),
                "Картинка продукта должна отображаться.");
        softAssert.assertEquals(
                foundProduct.findElement(By.tagName("button")).getText(),
                "Add to cart", "Текст кнопки должен быть верным.");
        softAssert.assertAll();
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
////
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