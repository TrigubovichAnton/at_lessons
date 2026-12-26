package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import lombok.Data;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
@Data
public class HomePage {
    private final SelenideElement loginButton = $x("//*[text()=' Signup / Login']");
    private final SelenideElement loggedInAsName = $x("//a[contains(text(), 'Logged in as')]");
    private final SelenideElement buttonDeleteAccount = $x("//*[text()=' Delete Account']");
    private final SelenideElement buttonHome = $x("//*[text()=' Home']");
    private final SelenideElement buttonProducts = $x("//*[text()=' Products']");


    public void openWebsite() {
        open("http://automationexercise.com");
    }

    public void clickLogin() {
        loginButton.click();
    }
}
