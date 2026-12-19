package org.example.bug.bug.project.swag.labs.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private By INPUT_LOGIN = By.xpath("//*[@id='user-name']");
    private By INPUT_PASSWORD = By.xpath("//*[@id='password']");
    private By LOGIN_BUTTON = By.xpath("//*[@id='login-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOPen() {
    }

    @Step("Производим логирование пользователя")
    public void loginByUsernameAndPawword(String username, String password) {
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }

    public LoginPage sendLogin(String username) {
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        return this;
    }

    public LoginPage sendPassword(String password) {
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        return this;
    }

    public LoginPage clickOnLoginButton() {
        driver.findElement(LOGIN_BUTTON).click();
        return this;
    }
}
