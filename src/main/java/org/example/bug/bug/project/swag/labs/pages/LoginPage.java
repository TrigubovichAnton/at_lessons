package org.example.bug.bug.project.swag.labs.pages;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.example.bug.bug.framework.elements.ButtonElement;
import org.example.bug.bug.framework.elements.InputElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.example.bug.bug.framework.driver_manager.DriverManager.getDriver;

@Log4j2
public class LoginPage extends BasePage {
    private By INPUT_LOGIN = By.xpath("//*[@id='user-name']");
    private By INPUT_PASSWORD = By.xpath("//*[@id='password']");
    private By LOGIN_BUTTON = By.xpath("//*[@id='login-button']");

    private InputElement inputLogin = new InputElement(INPUT_LOGIN, "Поле ввода логина");
    private InputElement inputPassword = new InputElement(INPUT_PASSWORD, "Поле ввода пароля");
    private ButtonElement loginButton = new ButtonElement(LOGIN_BUTTON, "Кнопка логин");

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

    public void loginByUsernameAndPasswordByElements() {
        log.info("Производим логирование пользователя ");
        inputLogin.inputText("standard_user");
        inputPassword.inputText("secret_sauce");
        loginButton.click();
    }
}

