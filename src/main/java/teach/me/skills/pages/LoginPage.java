package teach.me.skills.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private By INPUT_LOGIN = By.id("user-name");
    private By INPUT_PASSWORD = By.id("password");
    private By LOGIN_BUTTON = By.name("login-button");

    public void login(){
        driver.findElement(INPUT_LOGIN).sendKeys("standard_user");
        driver.findElement(INPUT_PASSWORD).sendKeys("secret_sauce");
        driver.findElement(LOGIN_BUTTON).click();
    }
}
