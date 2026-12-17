package lesson29test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visibleText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class SelenideTest {
    @Test(testName = "Тест функционала Key Presses")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";
        open("https://the-internet.herokuapp.com/");
        $(By.xpath("//*[text() = 'Key Presses']")).click();
        $(By.id("target")).setValue("123qweasd").press(Keys.BACK_SPACE);
        $(By.id("result")).shouldHave(visibleText(rightText), Duration.ofSeconds(1));
    }
}
