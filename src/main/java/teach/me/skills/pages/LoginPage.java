package teach.me.skills.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By INPUT_LOGIN = By.id("user-name");
    private By INPUT_PASSWORD = By.id("password");
    private By LOGIN_BUTTON = By.name("login-button");

    @Override
    public void waitPageOpen() {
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

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login() {
        driver.findElement(INPUT_LOGIN).sendKeys("standard_user");
        driver.findElement(INPUT_PASSWORD).sendKeys("secret_sauce");
        driver.findElement(LOGIN_BUTTON).click();
    }
    @Step("Производим логирование пользователя с username: {username}")
    public void loginByUsernameAndPassword(String username, String password) {
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }
}