package pages;

import DTO.ProductDTO;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;


public class ProductsPage extends BasePage {

    private By HEADER_LABEL = By.cssSelector(".header_label");
    private By PRODUCTS = By.className("inventory_item");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_LABEL));
    }

    public boolean isHeaderLabelDisplayed() {
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }

    public void verify(ProductDTO productDTO) {
        productDTO.getProductName().equals("");
        productDTO.getProductDescription().equals("");
        productDTO.setProductName("123213");

        getAllProductItem().get(0).getName();
        getAllProductItem().get(0).clickButton();
    }

    public List<ProductItem> getAllProductItem() {
        return driver.findElements(PRODUCTS).stream()
                .map(webElement -> new ProductItem(webElement))
                .toList();
    }

    public static class ProductItem {
        private WebElement root;

        private By NAME = By.className("inventory_item_name ");
        private By DESCRIPTION = By.className("inventory_item_desc");
        private By PRICE = By.className("inventory_item_price ");
        private By BUTTON = By.tagName("button");

        public ProductItem(WebElement root) {
            this.root = root;
        }

        public String getName() {
            return root.findElement(NAME).getText();
        }

        public void clickButton() {
            root.findElement(BUTTON).click();
        }
    }


    public void verifyProductByName(String productName, String productDescription, String productPrice, String productButtonText){
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        products.getFirst().findElement(By.className("inventory_item_name"));
        WebElement foundProduct = products.stream()
                .filter(webElement -> webElement
                        .findElement(By.className("inventory_item_name"))
                        .getText()
                        .equals(productName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Не найден продукт с таким именем: " + productName));
        String actualProductName = foundProduct.findElement(By.className("inventory_item_name")).getText();
        String actualProductDesc = foundProduct.findElement(By.className("inventory_item_desc")).getText();
        String actualProductPrice = foundProduct.findElement(By.className("inventory_item_price")).getText();
        boolean isProductImgDisplayed = foundProduct.findElement(By.className("inventory_item_img")).isDisplayed();
        String actualProductButtonText = foundProduct.findElement(By.tagName("button")).getText();
        Assert.assertEquals(actualProductName, productName, "Название продукта должно быть верным.");
        Assert.assertEquals(actualProductDesc, productDescription, "Описание продукта должно быть верным.");
        Assert.assertEquals(actualProductPrice, productPrice, "Цена продукта должно быть верной.");
        Assert.assertTrue(isProductImgDisplayed, "Картинка продукта должна отображаться.");
        Assert.assertEquals(actualProductButtonText, actualProductButtonText, "Текст кнопки продукта должен быть верным.");


    }
}
