package teach.me.skills.pages;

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
    public void waitPageObject() {
    }


    public boolean isLoginPage() {
        return driver.findElement(INPUT_LOGIN).isDisplayed();
    }

    public void loginByUsernameAndPassword(String username, String password) {
        sendKeysUsername(username);
        sendKeysPassword(password);
        clickOnLoginButton();
    }

    public LoginPage sendUsername(String username){
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        return this;
    }

    public LoginPage sendPassword(String password){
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