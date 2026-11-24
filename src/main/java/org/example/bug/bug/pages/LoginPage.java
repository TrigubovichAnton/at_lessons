package org.example.bug.bug.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    private By INPUT_LOGIN = By.xpath("//*[@id='user-name']");
    private By INPUT_PASSWORD = By.xpath("//*[@id='password']");
    private By LOGIN_BUTTON = By.xpath("//*[@id='login-button']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void loginByUsernameAndPawword(String username,String password){
driver.findElement(INPUT_LOGIN).sendKeys(username);
driver.findElement(INPUT_PASSWORD).sendKeys(password);
driver.findElement(LOGIN_BUTTON).click();
    }
    public void getLoginPage(){
        driver.get("https://www.saucedemo.com/");
    }
}
