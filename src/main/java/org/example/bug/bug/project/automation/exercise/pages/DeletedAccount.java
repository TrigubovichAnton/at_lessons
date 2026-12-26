package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import lombok.Data;

import static com.codeborne.selenide.Selenide.$x;
@Data
public class DeletedAccount {
    private final SelenideElement accountDeleteddMessage = $x("//*[@data-qa='account-deleted']");
    private final SelenideElement buttonContinue = $x("//*[@data-qa='continue-button']");
}
