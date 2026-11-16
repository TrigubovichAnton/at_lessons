package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage{
    public By INPUT_LOGIN = By.id("user-name");
    public By INPUT_PASSWORD = By.id("password");
    public By LOGIN_BUTTON = By.id("login-button");

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public boolean isLoginPage(){
        return driver.findElement(INPUT_LOGIN).isDisplayed();
    }

    public WebElement fieldLogin(){
        return driver.findElement(INPUT_LOGIN);
    }

    public WebElement fieldPassword(){
        return driver.findElement(INPUT_PASSWORD);
    }

    public WebElement buttonLogin(){
        return driver.findElement(LOGIN_BUTTON);
    }


    public void loginByUsernameAndPassword(String username, String password) {
        fieldLogin().sendKeys(username);
        fieldPassword().sendKeys(password);
        buttonLogin().click();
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
