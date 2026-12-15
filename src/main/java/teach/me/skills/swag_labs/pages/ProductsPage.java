package teach.me.skills.swag_labs.pages;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import teach.me.skills.swag_labs.DTO.ProductDTO;

import java.time.Duration;
import java.util.List;

public class ProductsPage extends BasePage {

    private final By HEADER_LABEL = By.cssSelector(".header_label");
    private final By SORT_DROPDOWN = By.cssSelector(".product_sort_container");
    private final By PRODUCT_PRICES = By.cssSelector(".inventory_item_price");
    private final By CART_BUTTON = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_LABEL));
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

    public void sortProductsByPriceHighToLow() {
        Select sortDropdown = new Select(driver.findElement(SORT_DROPDOWN));
        sortDropdown.selectByValue("hilo");
    }

    public double getProductPrice(int index) {
        List<WebElement> prices = driver.findElements(PRODUCT_PRICES);
        String priceText = prices.get(index).getText().replace("$", "");
        return Double.parseDouble(priceText);
    }

    public void addProductToCartByProductName(String productName) {
        By addButton = By.xpath("//div[contains(@class,'inventory_item')][.//*[contains(@class,'inventory_item_name') and normalize-space(.)='"
                + productName + "']]//button[contains(@id,'add-to-cart')]");
        driver.findElement(addButton).click();
    }

    public CartPage openCart() {
        driver.findElement(CART_BUTTON).click();
        return new CartPage(driver);
    }

    public void verifyProductByName(ProductDTO productDTO) {
        WebElement foundProduct = driver.findElements(By.className("inventory_item")).stream()
                .filter(product -> product
                        .findElement(By.className("inventory_item_name"))
                        .getText()
                        .equals(productDTO.getProductName()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "Не найден продукт с именем: " + productDTO.getProductName()));

        String actualProductName = foundProduct.findElement(By.className("inventory_item_name")).getText();
        String actualProductDescription = foundProduct.findElement(By.className("inventory_item_desc")).getText();
        String actualProductPrice = foundProduct.findElement(By.className("inventory_item_price")).getText();
        String actualProductButtonText = foundProduct.findElement(By.tagName("button")).getText();

        Assert.assertEquals(actualProductName, productDTO.getProductName(),
                "Название продукта не совпадает");
        Assert.assertEquals(actualProductDescription, productDTO.getProductDescription(),
                "Описание продукта не совпадает");
        Assert.assertEquals(actualProductPrice, productDTO.getProductPrice(),
                "Цена продукта не совпадает");
        Assert.assertTrue(foundProduct.findElement(By.tagName("img")).isDisplayed(),
                "Картинка продукта должна отображаться");
        Assert.assertEquals(actualProductButtonText, productDTO.getProductButtonText(),
                "Текст кнопки продукта не совпадает");

    }
}
