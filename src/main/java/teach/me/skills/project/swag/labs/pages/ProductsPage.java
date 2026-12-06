package teach.me.skills.project.swag.labs.pages;

//import org.apache.logging.log4j.core.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import teach.me.skills.project.swag.labs.dto.ProductDTO;

import java.util.List;


public class ProductsPage extends BasePage {

    private By HEADER_LABEL = By.cssSelector(".header_label");
    private By PRODUCTS = By.className("inventory_item");
    private By BURGER_MENU = By.id("react-burger-menu-btn");
    private By LOGOUT_SIDEBAR_LINK = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_LABEL));
    }

    public boolean isHeaderLabelDisplayed() {
        // ПРАВКА (production-код): раньше использовался driver.findElement(HEADER_LABEL) сразу после клика по Login.
        // Для "медленных" пользователей (например, performance_glitch_user на Swag Labs добавляет задержку ~5с)
        // заголовок ".header_label" мог ещё не появиться -> NoSuchElementException (flaky).
        // Теперь явно ждём появления заголовка через WebDriverWait и возвращаем false при таймауте.
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_LABEL));
            return driver.findElement(HEADER_LABEL).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public void verifyProductByName(String productName, String productDescription, String productPrice){
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        products.getFirst().findElement(By.className("inventory_item_name"));

        WebElement foundProduct = products.stream()
                .filter(webElement -> webElement
                                .findElement(By.className("inventory_item_name"))
                                .getText()
                                .equals(productName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Не найден продукт с таким именем: " +productName));

        String actualProductName = foundProduct.findElement(By.className("inventory_item_name")).getText();
        String actualProductDescription = foundProduct.findElement(By.className("inventory_item_desc")).getText();
        String actualProductPrice = foundProduct.findElement(By.className("inventory_item_price")).getText();
        boolean actualImage = foundProduct.findElement(By.tagName("img")).isDisplayed();
        boolean actualButton = foundProduct.findElement(By.tagName("button")).isDisplayed();

        Assert.assertEquals(actualProductName, productName, "Название продукта должно быть верным");
        Assert.assertEquals(actualProductDescription, productDescription, "Описание продукта должно быть верным");
        Assert.assertEquals(actualProductPrice, productPrice, "Цена должна быть верной");
        Assert.assertTrue(actualImage, "Картинки нет на странице");
        Assert.assertTrue(actualButton, "Кнопки нет на странице");
    }

//    public void verify(ProductDTO productDTO) {
//        productDTO.getProductName().equals("");
//        productDTO.getProductDescription().equals("");
//        productDTO.setProductName("123213");
//
//        getAllProductItem().get(0).getName();
//        getAllProductItem().get(0).clickButton();
//    }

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
}