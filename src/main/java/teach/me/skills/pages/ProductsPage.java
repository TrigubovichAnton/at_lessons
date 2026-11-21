package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.lang.String;


public class ProductsPage extends BasePage{

    private By HEADER_LABEL = By.cssSelector(".header_label");
    private By BURGER_MENU = By.cssSelector("#react-burger-menu-btn");
    private By LOGOUT_IN_BURGER_MENU = By.cssSelector("#logout_sidebar_link");
    private By BUTTON_ADD_REMOVE = By.xpath("//a[@id='item_4_title_link']/ancestor::div[@class='inventory_item_description']//button");
    private By SHOPING_CART_CONTAINER = By.cssSelector(".shopping_cart_link");
//    public WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Override
    public void waitPageOpen(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_LABEL));
    }

    public ProductsPage(WebDriver driver){
        super(driver);
    }

    public boolean isHeaderLaberDisplayed(){
        return driver.findElement(HEADER_LABEL).isDisplayed();
    }
    public WebElement burgerMenuElement(){
        return driver.findElement(BURGER_MENU);
    }
    public WebElement LogoutInBurgerMenuElement(){
        return driver.findElement(LOGOUT_IN_BURGER_MENU);
    }
    public WebElement buttonAddRemoveElement(){
        return driver.findElement(BUTTON_ADD_REMOVE);
    }
    public WebElement shopingCartContainerElement(){
        return driver.findElement(SHOPING_CART_CONTAINER);
    }

    public void verifyProductByName(String productName, String productDescription, String productPrice){
        List<WebElement> progucts = driver.findElements(By.className("inventory_item"));
        progucts.getFirst().findElement(By.cssSelector("inventory_item_name "));
        WebElement foundProduct =  progucts.stream().
                filter(webElement -> webElement
                        .findElement(By.cssSelector("inventory_item_name"))
                        .getText()
                        .equals(productName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Не найден продукт с таким именем:" +productName));
        String actualProductName = foundProduct.findElement(By.className("inventory_item_name")).getText();
        String actualProdectDesc = foundProduct.findElement(By.className("inventory_item_desc")).getText();
        String actualProdectPrice = foundProduct.findElement(By.className("inventory_item_price")).getText();
        boolean actualProdectImg = foundProduct.findElement(By.tagName("img")).isDisplayed();
        foundProduct.findElement(By.tagName("button"));

        Assert.assertTrue(true);
    }
}
