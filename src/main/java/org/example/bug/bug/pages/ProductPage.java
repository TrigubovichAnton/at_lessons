package org.example.bug.bug.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {
    private By TITLE = By.className("app_logo");
    private By BUTTON = By.id("add-to-cart-sauce-labs-bike-light");
    private By CART = By.xpath("//*[@aria-label='Cart, 1 items']");
    private By BURGER_MENU_BUTTON = By.id("react-burger-menu-btn");
    private By LOGOUT_BUTTON = By.id("logout_sidebar_link");
    private String carttext;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return driver.findElement(TITLE).getText();
    }
    public void ButtonClick(){
        driver.findElement(BUTTON).click();
    }
    public String CartText(){
        return carttext = driver.findElement(CART).getText();
    }
    public void clickBurgerMenu() {
        driver.findElement(BURGER_MENU_BUTTON).click();
    }public void logOut() {
        driver.findElement(LOGOUT_BUTTON).click();
    }
    public WebElement logoutButtonElement() {
        return driver.findElement(LOGOUT_BUTTON);
    }
}
