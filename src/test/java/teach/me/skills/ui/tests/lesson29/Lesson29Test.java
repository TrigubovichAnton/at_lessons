package teach.me.skills.ui.tests.lesson29;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.junit5.TextReportExtension;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static teach.me.skills.framework.driver_manager.DriverManager.getPathToDownloadsFolder;
import com.codeborne.selenide.testng.TextReport;

@Listeners({TextReport.class})
public class Lesson29Test {

    @BeforeMethod(alwaysRun = true)
    public void init() {
        Configuration.browser = "firefox"; //firefox, edge
        Configuration.browserSize = "1530x740";
        Configuration.pageLoadTimeout = 10000;
        Configuration.timeout = 3000;

        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addPreference("browser.download.folderList", 2);
        // Передаем абсолютный путь к папке скачивания
        firefoxOptions.addPreference("browser.download.dir", getPathToDownloadsFolder());
        // Скрываем окно со списком загрузок при старте скачивания
        firefoxOptions.addPreference("browser.download.manager.showWhenStarting", false);
        firefoxOptions.addPreference("browser.download.ui.showAlertOnComplete", false);
//        firefoxOptions.addArguments("--headless=new");
        Configuration.browserCapabilities.setCapability(FirefoxOptions.FIREFOX_OPTIONS, firefoxOptions);
    }

    @Test(testName = "Тест функционала Key Presses")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";
        open("https://the-internet.herokuapp.com/");
        $(By.xpath("//*[text() = 'Key Presses']")).click();
        $(By.id("target")).setValue("123qwasd").press(Keys.BACK_SPACE);

        $(By.id("result")).shouldHave(visibleText(rightText), Duration.ofSeconds(1));
    }

    @Test
    public void checkMainTest(){
        open("https://javarush.com/");
        $x("//a[@href='#about']").shouldHave(exactText("О курсах"));
    }

    @Test(testName = "Проверка страница задач и фильтрации на ней")
    public void checkTasksAndSearchTest(){
        open("https://javarush.com/");
        $x("//a[@href='/tasks']").click();
        $("div.search").shouldHave(exist);
        sleep(1000);
        $$("ul.tasks-list li.tasks-list__item").shouldHave(size(12));
        $("div.filter__slot input").setValue("Первая команда");
        $("div.search__button button").click();
        sleep(1000);
        $$("ul.tasks-list li.tasks-list__item").shouldHave(size(1));
    }

}
