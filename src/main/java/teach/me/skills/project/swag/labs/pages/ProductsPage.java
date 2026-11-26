package teach.me.skills.project.swag.labs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import teach.me.skills.project.swag.labs.dto.ProductDTO;

import java.util.List;

public class ProductsPage extends BasePage {

    private By HEADER_LABEL = By.cssSelector(".header_label");
    private By PRODUCTS = By.className("inventory_item");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen() {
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
}
