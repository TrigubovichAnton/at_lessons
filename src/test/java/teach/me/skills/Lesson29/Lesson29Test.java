package teach.me.skills.Lesson29;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class Lesson29Test {

    @BeforeMethod(alwaysRun = true)
    public void init() {
        // Страница открывается в самом тесте через open(...), как на фото.
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        closeWebDriver();
    }

    @Test(testName = "Тест функционала Key Presses")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";

        open("https://the-internet.herokuapp.com/");
        $(By.xpath("//*[text() = 'Key Presses']")).click();
        $(By.id("target")).setValue("123qweasd").press(Keys.BACK_SPACE);
    }
}
