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

    public WebElement fieldLogin(){
        return driver.findElement(INPUT_LOGIN);
    }
    public WebElement fieldPassword(){
        return driver.findElement(INPUT_PASSWORD);
    }
    public WebElement buttonLogin(){
        return driver.findElement(LOGIN_BUTTON);
    }

    //Метод входа в систему
    public void loginByUsernameAndPassword(String username, String password) {
        sendKeysUsername(username);
        sendKeysPassword(password);
        clickOnLoginButton();
    }

    //Метод ввода логина
    public void sendKeysUsername(String username) {
        fieldLogin().sendKeys(username);
    }
    //Метод ввода пароля
    public void sendKeysPassword(String password) {
        fieldPassword().sendKeys(password);
    }
    //Метод клика по кнопку login
    public void clickOnLoginButton() {
        buttonLogin().click();
    }
}
