package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import lombok.Data;

import static com.codeborne.selenide.Selenide.$x;
@Data
public class CreatedAccountPage {
    private final SelenideElement accountCreatedMessage = $x("//*[@data-qa='account-created']");
    private final SelenideElement buttonContinue = $x("//*[@data-qa='continue-button']");

}
