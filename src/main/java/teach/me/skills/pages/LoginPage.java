package teach.me.skills.pages;

import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By INPUT_LOGIN = By.id("user-name");
    private By INPUT_PASSWORD = By.id("password");
    private By LOGIN_BUTTON = By.name("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOpen() {
    }

    public boolean isLoginPage() {
        return driver.findElement(INPUT_LOGIN).isDisplayed();
    }

    @Step("Производим логирование пользователя с username: {username}")
    public void loginByUsernameAndPassword(String username, @Param(mode = Parameter.Mode.MASKED) String password) {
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

    public void sendKeysUsername(String username) {
        driver.findElement(INPUT_LOGIN).sendKeys(username);
    }

    public void sendKeysPassword(String password) {
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
    }
}
