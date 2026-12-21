package teach.me.skills.Lesson29;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class Homework29Test {

    private static final String YANDEX_URL = "https://yandex.by/";
    private static final By SEARCH_FIELD = By.cssSelector(
            "input[name='text'], textarea[name='text']"
    );
    private static final By CLEAR_CONTROL = By.cssSelector(
            "button[aria-label='Очистить'], [data-testid='input-clear']"
    );
    private static final String SEARCH_TEXT = "Minsk";

    @BeforeMethod(alwaysRun = true)
    public void openYandex() {

        open(YANDEX_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {

        closeWebDriver();
    }

    @Test(testName = "Поиск по ключевому слову")
    public void searchByKeywordTest()
    {

        $(SEARCH_FIELD).setValue(SEARCH_TEXT).press(Keys.ENTER);
        $(SEARCH_FIELD).shouldHave(value(SEARCH_TEXT));
        $("body").shouldHave(text(SEARCH_TEXT));
    }

    @Test(testName = "Очистка введенного текста поиска")
    public void clearSearchTextTest() {

        $(SEARCH_FIELD).setValue(SEARCH_TEXT).press(Keys.ENTER);
        $(SEARCH_FIELD).shouldHave(value(SEARCH_TEXT));

        $(CLEAR_CONTROL).shouldBe(visible).click();

        $(SEARCH_FIELD).shouldBe(empty);
        $(CLEAR_CONTROL).shouldNotBe(visible);
        $("body").shouldHave(text(SEARCH_TEXT));
    }
}
