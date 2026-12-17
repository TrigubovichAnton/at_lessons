package teach.me.skills.ui.tests.lesson29;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

@Log4j2
public class SelenideLoginPage {

    private final SelenideElement inputLogin = $(By.id("user-name"));
    private final SelenideElement inputPassword = $(By.id("password"));
    private final SelenideElement loginButton = $(By.name("login-button"));

    public boolean isLoginPage() {
        return inputLogin.isDisplayed();
    }

    @Step("Производим логирование пользователя с username: {username}")
    public void loginByUsernameAndPassword(String username, @Param(mode = Parameter.Mode.MASKED) String password) {
        log.info("Производим логирование пользователя с username: {username}");
        inputLogin.setValue(username);
        inputPassword.setValue(password);
        loginButton.click();
    }

    public SelenideLoginPage sendLogin(String username) {
        inputLogin.sendKeys(username);
        return this;
    }

    public SelenideLoginPage sendPassword(String password) {
        inputPassword.sendKeys(password);
        return this;
    }

    public SelenideLoginPage clickOnLoginButton() {
        loginButton.click();
        return this;
    }
}
