package lesson29test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class GismeteoTest {
    @Test(testName = "TC-02")
    public void changePeriod() {
        open("https://www.gismeteo.by/");
        $("h1").shouldBe(visible);
        $("[data-stat-value='tomorrow']").click();
        $("[class = 'nav-link link-white is-active']").shouldHave(text("Завтра"));
        $("[data-stat-value='tomorrow']").shouldHave(attribute("data-stat-value"));
        $("h1").shouldHave(text("Погода в Минске на завтра"));
        $("[data-stat-value='10-days']").click();
        $("h1").shouldHave(text("Погода в Минске на 10 дней"));
    }

    @Test(testName = "TC-03")
    public void changeTemperature() {
        open("https://www.gismeteo.by/");
        $("[class='unauthorized-button']").click();
        $("[name='unit-temperature']").getSelectedOption().shouldHave(attribute("value", "c"));
        $("[name='unit-temperature']").selectOption(1);
        $("[name='unit-temperature']").getSelectedOption().shouldHave(attribute("value", "f"));
    }
}
