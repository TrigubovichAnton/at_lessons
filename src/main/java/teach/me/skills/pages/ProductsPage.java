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
    private By ABOUT_IN_BURGER_MENU = By.cssSelector("#about_sidebar_link");
    private By BUTTON_ADD_REMOVE = By.xpath("//a[@id='item_4_title_link']/ancestor::div[@class='inventory_item_description']//button");
    private By SHOPING_CART_CONTAINER = By.cssSelector(".shopping_cart_link");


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
    public WebElement logoutInBurgerMenuElement(){
        return driver.findElement(LOGOUT_IN_BURGER_MENU);
    }
    public WebElement aboutInBurgerMenuElement(){return driver.findElement(ABOUT_IN_BURGER_MENU);
    }
    public WebElement buttonAddRemoveElement(){
        return driver.findElement(BUTTON_ADD_REMOVE);
    }
    public WebElement shopingCartContainerElement(){
        return driver.findElement(SHOPING_CART_CONTAINER);
    }
}
