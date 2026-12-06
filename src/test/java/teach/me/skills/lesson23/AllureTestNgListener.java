package teach.me.skills.lesson23;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

import static teach.me.skills.pages.driver_manager.DriverManager.getDriver;

public class AllureTestNgListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        attachScreenshot();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Полезно, если тест пропустился из-за падения @BeforeMethod
        if (result.getThrowable() != null) {
            attachScreenshot();
        }
    }

    private void attachScreenshot() {
        WebDriver driver = getDriver();
        if (driver != null) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(
                        "Скриншот при падении",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                );
            } catch (Exception e) {
                System.err.println("Не удалось сделать скриншот: " + e.getMessage());
            }
        }
    }
}