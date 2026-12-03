package org.example.bug.bug.pages;

import org.example.bug.bug.dto.ProductDTO;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class ProductPage extends BasePage {
    private By Title = By.xpath("//*[@id='header_container']/div[1]/div[2]/div");
    private By Sort = By.xpath("//*[@class='product_sort_container']");
    private By HightToLow = By.xpath("//*[@value='hilo']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOPen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Title));
    }

    public String getHeaderText() {
        return driver.findElement(Title).getText();
    }

    public void CliclSort() {
        driver.findElement(Sort).click();
    }

    public void CliclHightToLow() {
        driver.findElement(HightToLow).click();
    }

    public void verify(ProductDTO productDTO) {
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        WebElement foundProduct = products.stream()
                .filter(webElement -> webElement
                        .findElement(By.className("inventory_item_name"))
                        .getText()
                        .equals(productDTO.getProductName()))
                .findFirst().
                orElseThrow(() -> new NoSuchElementException("Не найден продукт с таким именем" + productDTO.getProductName()));
        String actualProductName = foundProduct.findElement(By.className("inventory_item_name")).getText();
        String actualProductDesc = foundProduct.findElement(By.className("inventory_item_desc")).getText();
        String actualProductPrice = foundProduct.findElement(By.className("inventory_item_price")).getText();
        boolean isProductImgDisplayed = foundProduct.findElement(By.className("inventory_item_img")).isDisplayed();
        //foundProduct.findElement(By.tagName("button"));
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(actualProductName, productDTO.getProductName(), "Название продукта должно быть верным.");
        softAssert.assertEquals(actualProductDesc, productDTO.getDescription(), "Описание продукта должно быть верным.");
        softAssert.assertEquals(actualProductPrice, productDTO.getPrice(), "Цена продукта должно быть верной.");
        softAssert.assertTrue(isProductImgDisplayed, "Картинка продукта должна отображаться.");
        softAssert.assertEquals(productDTO.getProductButtonText(), "Add to cart", "Текст кнопки продукта должна отображаться.");
        softAssert.assertAll();
    }
}
