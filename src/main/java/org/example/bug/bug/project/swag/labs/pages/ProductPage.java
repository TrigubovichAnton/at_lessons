package org.example.bug.bug.project.swag.labs.pages;

import lombok.extern.log4j.Log4j2;
import org.example.bug.bug.framework.elements.ButtonElement;
import org.example.bug.bug.framework.elements.DropdownElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

@Log4j2
public class ProductPage extends BasePage {
    private By TITLE = By.xpath("//*[@id='header_container']/div[1]/div[2]/div");
    private By SORT = By.xpath("//*[@class='product_sort_container']");
    private By HIGHTTOLOW = By.xpath("//*[@value='hilo']");
    private By INVENTORY_ITEM = By.className("inventory_item");
    private By BUTTON_BACKPACK_ADD_TO_CART = By.id("add-to-cart-sauce-labs-backpack");
    private By SHOPPING_CART_LINK = By.className("shopping_cart_link");

    DropdownElement priceHightToLowByText = new DropdownElement(SORT, "Сортировка по цене Hight to Low");
    ButtonElement addToCart = new ButtonElement(BUTTON_BACKPACK_ADD_TO_CART, "Кнопка карты рюкзака - добавить в корзину");
    ButtonElement clickToCart = new ButtonElement(SHOPPING_CART_LINK, "Кнопка корзины");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOPen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
    }

    public String getHeaderText() {
        return driver.findElement(TITLE).getText();
    }

    public void cliclSort() {
        driver.findElement(SORT).click();
    }

    public void cliclHightToLow() {
        driver.findElement(HIGHTTOLOW).click();
    }

    public void verifyProductByName(String productName, String productDesc, String productPrice, String productButtonText) {
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        WebElement foundProduct = products.stream()
                .filter(webElement -> webElement
                        .findElement(By.className("inventory_item_name"))
                        .getText()
                        .equals(productName))
                .findFirst().
                orElseThrow(() -> new NoSuchElementException("Не найден продукт с таким именем" + productName));
        String actualProductName = foundProduct.findElement(By.className("inventory_item_name")).getText();
        String actualProductDesc = foundProduct.findElement(By.className("inventory_item_desc")).getText();
        String actualProductPrice = foundProduct.findElement(By.className("inventory_item_price")).getText();
        boolean isProductImgDisplayed = foundProduct.findElement(By.tagName("img")).isDisplayed();
        foundProduct.findElement(By.tagName("button"));
        Assert.assertEquals(actualProductName, productName, "Название продукта должно быть верным.");
        Assert.assertEquals(actualProductDesc, productDesc, "Описание продукта должно быть верным.");
        Assert.assertEquals(actualProductPrice, productPrice, "Цена продукта должно быть верной.");
        Assert.assertTrue(isProductImgDisplayed, "Картинка продукта должна отображаться.");
    }

    public void sortHightToLow() {
        priceHightToLowByText.selectByText("Price (high to low)");
    }

    public String getActiveOptionText() {
        return driver.findElement(By.className("active_option")).getText();
    }

    public void AddToCartBackpack() {
        addToCart.click();
    }

    public String getCartAriaLabel() {
        return driver.findElement(SHOPPING_CART_LINK).getAttribute("aria-label");
    }

    public void clickCart() {
        clickToCart.click();
    }
}
