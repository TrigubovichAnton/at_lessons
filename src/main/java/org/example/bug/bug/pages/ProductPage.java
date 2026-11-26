package org.example.bug.bug.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private By Title = By.className("app_logo");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return driver.findElement(Title).getText();
    }
}
