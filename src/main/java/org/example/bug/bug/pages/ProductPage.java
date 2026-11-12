package org.example.bug.bug.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductPage extends BasePage {
    private By Title = By.xpath("//*[@id='header_container']/div[1]/div[2]/div");
    private By cart = By.xpath("//*[@class='inventory_item']");
    private By buttons = By.xpath("//*[@class='btn btn_primary btn_small btn_inventory ']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return driver.findElement(Title).getText();
    }
    public int productCount(){
        List<WebElement> carts = driver.findElements(cart);
        return carts.size();
    }
    public int buttons(){
        List<WebElement> carts = driver.findElements(buttons);
        return carts.size();
    }
}
