package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import lombok.Data;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

@Data
public class CreateAccountPage {
    private final SelenideElement enterAccountInformation = $x("//*[text() = 'Enter Account Information']");
    private final SelenideElement password = $x("//input[@id='password']");
    private final SelenideElement genderMr = $x("//div//label[@for='id_gender1']");
    private final SelenideElement days = $x("//*[@id = 'days']");
    private final SelenideElement months = $x("//*[@id = 'months']");
    private final SelenideElement years = $x("//*[@id = 'years']");
    private final SelenideElement newsletter = $x("//*[@id = 'newsletter']");
    private final SelenideElement optin = $x("//*[@id = 'optin']");
    private final SelenideElement firstName = $x("//*[@id = 'first_name']");
    private final SelenideElement lastName = $x("//*[@id = 'last_name']");
    private final SelenideElement company = $x("//*[@id = 'company']");
    private final SelenideElement address1 = $x("//*[@id = 'address1']");
    private final SelenideElement address2 = $x("//*[@id = 'address2']");
    private final SelenideElement country = $x("//*[@id = 'country']");
    private final SelenideElement state = $x("//*[@id = 'state']");
    private final SelenideElement city = $x("//*[@id = 'city']");
    private final SelenideElement zipcode = $x("//*[@id = 'zipcode']");
    private final SelenideElement mobileNumber = $x("//*[@id = 'mobile_number']");
    private final SelenideElement buttonCreateAccount = $x("//*[@data-qa='create-account']");

    public void sendText(SelenideElement el, String text) {
        el.shouldBe(visible).setValue(text);
    }

    public void fillAccountInformation() {
        genderMr.click();
        sendText(password, "12345");
        days.selectOption("1");
        months.selectOption("January");
        years.selectOption("1900");
        newsletter.click();
        optin.click();
    }
    public void fillAdressInformation(){
sendText(firstName,"ivan");
sendText(lastName,"ivanov");
sendText(company,"coca-cola");
sendText(address1,"Minsk1");
sendText(address2,"Minsk2");
country.selectOption("Singapore");
sendText(state,"state");
sendText(city,"city");
sendText(zipcode,"7788");
sendText(mobileNumber,"+375330000000");
buttonCreateAccount.click();
    }
}
