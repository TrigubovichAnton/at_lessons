package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import lombok.Data;
import org.testng.annotations.AfterMethod;

import static com.codeborne.selenide.Selenide.$x;
@Data
public class LoginPage {
    private final SelenideElement loginNameInput = $x("//*[@data-qa='signup-name']");
    private final SelenideElement loginEmailInput = $x("//*[@data-qa='signup-email']");
    private final SelenideElement signUpButton = $x("//*//*[@data-qa='signup-button']");
    private final SelenideElement textNewUserSignup = $x("//h2[text()='New User Signup!']");

    public void newUserSignUp(String name, String email) {
        loginNameInput.sendKeys(name);
        loginEmailInput.sendKeys(email);
        signUpButton.click();
    }
}
