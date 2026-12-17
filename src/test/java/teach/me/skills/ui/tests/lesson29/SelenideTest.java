package teach.me.skills.ui.tests.lesson29;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.framework.factory.ChromeDriverFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.visibleText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static teach.me.skills.framework.driver_manger.DriverManager.getPathToDownloadsFolder;
import static teach.me.skills.ui.tests.BaseTest.SWAG_LABS_LOGIN_PAGE_URL;
import static teach.me.skills.ui.tests.BaseTest.THE_INTERNET_PAGE_URL;

public class SelenideTest {

    @BeforeMethod(alwaysRun = true)
    public void init() {
        Configuration.browser = "chrome"; //firefox, edge
        Configuration.browserSize = "1510x740";
        Configuration.pageLoadTimeout = 10000;
        Configuration.timeout = 3000;
        Configuration.reportsUrl = "";
        Configuration.headless = false;

        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("download.default_directory", getPathToDownloadsFolder());
        expOptions.put("download.prompt_for_download", false);
        expOptions.put("download.directory_upgrade", true);
        expOptions.put("plugins.always_open_pdf_externally", true);
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);
        Configuration.browserCapabilities.setCapability(ChromeOptions.CAPABILITY, chromeOptions);

        WebDriverRunner.setWebDriver(new ChromeDriverFactory().createDriver());
    }

    @Test(testName = "Тест функционала Key Presses")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";
        open(THE_INTERNET_PAGE_URL);
        $(By.xpath("//*[text() = 'Key Presses']")).click();
        $(By.id("target")).setValue("123qweasd").press(Keys.BACK_SPACE);

        $(By.id("result")).shouldHave(visibleText(rightText), Duration.ofSeconds(1));
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        SelenideLoginPage loginPage = new SelenideLoginPage();
        open(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        $(".header_label").should(visible);
    }
}
