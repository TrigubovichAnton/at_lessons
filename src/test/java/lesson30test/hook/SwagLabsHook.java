package lesson30test.hook;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

    public class SwagLabsHook {
        public static WebDriver driver;

        @Before
        public void setUp() {
            driver = new ChromeDriver();
        }

        @After
        public void quit() {
            if (driver != null) {
                driver.quit();
            }
        }
    }


