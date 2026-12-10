package teach.me.skills.project.swag.labs.pages;

import io.qameta.allure.Param;
import io.qameta.allure.model.Parameter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import teach.me.skills.framework.elements.ButtonElement;
import teach.me.skills.framework.elements.InputElement;

public class LoginPage extends BasePage {

    private By INPUT_LOGIN = By.id("user-name");
    private By INPUT_PASSWORD = By.id("password");
    private By LOGIN_BUTTON = By.name("login-button");

    private InputElement inputLogin = new InputElement(INPUT_LOGIN, "Поле ввода логина");
    private InputElement inputPassword = new InputElement(INPUT_PASSWORD, "Поле ввода пароля");
    private ButtonElement loginButton = new ButtonElement(LOGIN_BUTTON, "Кнопка авторизации");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageObject() {
    }

    public boolean isLoginPage() {
        return driver.findElement(INPUT_LOGIN).isDisplayed();
    }

    public void loginByUsernameAndPassword(String username, @Param(mode = Parameter.Mode.MASKED) String password) {
        sendKeysUsername(username);
        sendKeysPassword(password);
        clickOnLoginButton();
    }

    public LoginPage sendUsername(String username){
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        return this;
    }

    public LoginPage sendPassword(@Param(mode = Parameter.Mode.MASKED) String password){
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        return this;
    }

    public void sendKeysUsername(String username) {
        driver.findElement(INPUT_LOGIN).sendKeys(username);
    }

    public void sendKeysPassword(String password) {
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
    }

    public void clickOnLoginButton() {
        driver.findElement(LOGIN_BUTTON).click();
    }
}