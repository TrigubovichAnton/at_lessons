package teach.me.skills.ui.tests.homework_17;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class TheInternetTests {
    ChromeDriver driver;

    abstract String getPageUrl();

    @BeforeMethod
    public void init() {
        driver = new ChromeDriver();
        driver.get(getPageUrl());
    }

    @AfterMethod
    public void close() {
        driver.quit();
    }
}
