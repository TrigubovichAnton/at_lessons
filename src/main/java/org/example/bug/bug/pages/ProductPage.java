package org.example.bug.bug.pages;

import lombok.extern.log4j.Log4j2;
import org.example.bug.bug.dto.ProductDTO;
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
public void cliclSort(){
        driver.findElement(Sort).click();
}
    public void cliclHightToLow(){
        driver.findElement(HightToLow).click();
    }
    public void verifyProductByName(ProductDTO productDTO) {
        log.info("Поиск товара {} на странице",productDTO.getProductName());
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
 //       products.getFirst().findElement(By.className("inventory_item_name"));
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
        String actualProductButtonText = foundProduct.findElement(By.tagName("button")).getText();
        boolean isProductImgDisplayed = foundProduct.findElement(By.tagName("img")).isDisplayed();
        foundProduct.findElement(By.tagName("button"));
        log.info("Проверка: сравнение параметров товара с ожидаемым");
        Assert.assertEquals(actualProductName, productDTO.getProductName(), "Название продукта должно быть верным.");
        Assert.assertEquals(actualProductDesc, productDTO.getProductDescription(), "Описание продукта должно быть верным.");
        Assert.assertEquals(actualProductPrice, productDTO.getProductPrice(), "Цена продукта должно быть верной.");
        Assert.assertTrue(isProductImgDisplayed, "Картинка продукта должна отображаться.");
        Assert.assertEquals(actualProductButtonText, productDTO.getProductButtonText(), "Текст кнопки продукта должна отображаться.");

    }
}
