package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage extends BasePage{

    private By HEADER_LABEL = By.cssSelector(".header_label");
    private By BURGER_MENU = By.cssSelector("#react-burger-menu-btn");
    private By LOGOUT_IN_BURGER_MENU = By.cssSelector("#logout_sidebar_link");
    private By BUTTON_ADD_REMOVE = By.xpath("//a[@id='item_4_title_link']/ancestor::div[@class='inventory_item_description']//button");
    private By SHOPING_CART_CONTAINER = By.cssSelector(".shopping_cart_link");
    private By PRODUCT_SORT_CONTAINER = By.cssSelector(".product_sort_container");

    private By PRICE_ONE = By.xpath("(//div[@class='inventory_item_price'])[1]");
    private By PRICE_TWO = By.xpath("(//div[@class='inventory_item_price'])[2]");


    public WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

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
    public WebElement prodectSortContainerElement(){
        return driver.findElement(PRODUCT_SORT_CONTAINER);
    }

    public WebElement priceOneElement(){
        return driver.findElement(PRICE_ONE);
    }
    public WebElement priceTwoElement(){
        return driver.findElement(PRICE_TWO);
    }
}
