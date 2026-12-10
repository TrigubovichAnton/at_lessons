package teach.me.skills.ui.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import teach.me.skills.ui.tests.lesson_23.AllureTestNgListener;

import java.time.Duration;

import static teach.me.skills.framework.driver_manager.DriverManager.*;

@Listeners(AllureTestNgListener.class)
public class BaseTest {
    public String SWAG_LABS_LOADING_PAGE_URL = "https://www.saucedemo.com";
    public String SWAG_LABS_PRODUCTS_PAGE_URL = SWAG_LABS_LOADING_PAGE_URL + "/inventory.html";

    @BeforeMethod
    public void init() {
        createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (!result.isSuccess() && getDriver() != null){

        }
        closeDriver();
    }

    public void openPage(String URL){
        getDriver().get(URL);
    }

    public static void waitForJQueryAjax(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(webDriver -> {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;
            // Проверяем, загружен ли jQuery, и равны ли активные запросы нулю
            return (Boolean) js.executeScript(
                    "return (window.jQuery !== undefined) && (jQuery.active === 0);"
            );
        });
    }
}
