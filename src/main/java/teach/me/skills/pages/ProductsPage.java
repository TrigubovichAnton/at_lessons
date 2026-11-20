package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class ProductsPage extends BasePage {

    private By HEADER_LABEL = By.cssSelector(".header_label");
    public By SORT_CONTAINER = By.className("product_sort_container");
    public By PRODUCT_NAME = By.className("inventory_item_name");
    public By PRODUCT_DESCRIPTION = By.className("inventory_item_desc");
    public By PRODUCT_PRICE = By.className("inventory_item_price");
    public By ADD_TO_CART_BUTTON = By.tagName("button");
    public By PRODUCT_IMAGE = By.tagName("img");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageObject() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_LABEL));
    }

    public boolean productNameCheck(String expectedText){
        return expectedText.equals(driver.findElement(PRODUCT_NAME).getText());
    }

    public boolean productDescriptionCheck(String expectedText){
        return expectedText.equals(driver.findElement(PRODUCT_DESCRIPTION).getText());
    }

    public boolean productPriceCheck(String expectedText){
        return expectedText.equals(driver.findElement(PRODUCT_PRICE).getText());
    }

    public void verifyProductByName(String productName, String productDescription, String productPrice){
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        products.getFirst().findElement(PRODUCT_NAME);
        WebElement foundProduct = products.stream()
                .filter(webElement -> webElement
                        .findElement(PRODUCT_NAME)
                        .getText()
                        .equals(productName)
                )
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Не найден элемента с именем"+productName));

        String actualProductName = foundProduct.findElement(PRODUCT_NAME).getText();
        String actualProductDescription = foundProduct.findElement(PRODUCT_DESCRIPTION).getText();
        String actualProductPrice = foundProduct.findElement(PRODUCT_PRICE).getText();
        WebElement image = foundProduct.findElement(PRODUCT_IMAGE);
        WebElement button = foundProduct.findElement(ADD_TO_CART_BUTTON);

        Assert.assertEquals(actualProductName, productName);
        Assert.assertEquals(actualProductDescription, productDescription);
        Assert.assertEquals(actualProductPrice, productPrice);
        Assert.assertTrue(image.isDisplayed());
        Assert.assertTrue(button.isDisplayed());
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

}