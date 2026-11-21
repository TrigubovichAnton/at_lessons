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

    @Override
    public void waitPageOpen(){}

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

    /*LoginPage указываем для того, что бы данный метод можно было использовать в связке без объявления
    loginPage
        .sendKeysUsername(username)
        .sendKeysPassword(password)
        .clickOnLoginButton();
     */
    public LoginPage sendKeysUsername(String username)
    {
        driver.findElement(INPUT_LOGIN).sendKeys(username);
        return this;
    }

    public LoginPage sendKeysPassword(String password) {
        driver.findElement(INPUT_PASSWORD).sendKeys(password);
        return this;
    }

    public LoginPage clickOnLoginButton() {
        driver.findElement(LOGIN_BUTTON).click();
        return this;
    }
}
