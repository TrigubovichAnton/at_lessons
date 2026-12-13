package org.example.bug.bug.pages;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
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
        log.info("Авторизация пользователя");
        log.info("Ввод логина");
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        log.info("Ввод пароля");
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        log.info("клик по кнопке входа");
        driver.findElement(LOGIN_BUTTON).click();
    }

    public LoginPage sendLogin(String username) {
        log.info("Ввод логина");
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        return this;
    }

    public LoginPage sendPassword(String password) {
        log.info("Ввод пароля");
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        return this;
    }

    public LoginPage clickOnLoginButton() {
        log.info("клик по кнопке входа");
        driver.findElement(LOGIN_BUTTON).click();
        return this;
    }
}
