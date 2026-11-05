package org.example.bug.bug.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private By Title = By.xpath("//*[@id='header_container']/div[1]/div[2]/div");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return driver.findElement(Title).getText();
    }
}
