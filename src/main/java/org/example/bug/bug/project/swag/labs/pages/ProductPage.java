package org.example.bug.bug.project.swag.labs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Title));

    }

    public String getHeaderText() {
        return driver.findElement(Title).getText();
    }
public void CliclSort(){
        driver.findElement(Sort).click();
}
    public void CliclHightToLow(){
        driver.findElement(HightToLow).click();
    }
    public void verifyProductByName(String productName,String productDesc,String productPrice,String productButtonText) {
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
 //       products.getFirst().findElement(By.className("inventory_item_name"));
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
//        Assert.assertEquals(actualProductButtonText, actualProductButtonText, "Текст кнопки продукта должна отображаться.");

    }
}
