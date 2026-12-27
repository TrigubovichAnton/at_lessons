package teach.me.skills.ui.tests;

import io.qameta.allure.Attachment;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.framework.driver_manager.DriverManager;
import teach.me.skills.project.swag.labs.dto.ProductDTO;


import java.time.Duration;

import static teach.me.skills.framework.driver_manager.DriverManager.*;

@Log4j2
public abstract class BaseTest {

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String THE_INTERNET_PAGE_URL = "https://the-internet.herokuapp.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";

    @BeforeMethod(alwaysRun = true)
    public void init() {
        createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (!result.isSuccess() && getDriver() != null)
            takeAllureScreenshot(getDriver());
        closeDriver();
    }

    public void openPage(String pageUrl) {
        getDriver().get(pageUrl);
    }

    /**
     * Возвращает WebDriver текущего потока.
     *
     * ПРАВКА: ранее тесты обращались к {@code getDriver()} без объявления такого метода
     * в тест-классах (полагались на статический импорт {@link teach.me.skills.framework.driver_manager.DriverManager#getDriver()}
     * в BaseTest, который не наследуется в наследники). Из-за этого сборка тестов падала
     * с "cannot find symbol: method getDriver()". Добавлен общий accessor в базовый класс.
     */
//    public static WebDriver getDriver() {
//        return DriverManager.createDriver();
//    }


    @Attachment(value = "Скриншот при падении", type = "image/png", fileExtension = ".png")
    public void takeAllureScreenshot(WebDriver driver) {
        try {
            log.info("Скриншот экрана при падении");
            ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            log.error("Ошибка при снятии скриншота: {}", e.getMessage());
        }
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

    public ProductDTO getProductForTest() {
        return ProductDTO.builder()
                .productName("Sauce Labs Backpack")
                .productDescription("carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.")
                .productPrice("$29.99")
                .build();
    }
}