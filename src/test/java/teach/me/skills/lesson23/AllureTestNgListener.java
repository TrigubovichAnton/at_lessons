package teach.me.skills.lesson23;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IHookCallBack;
import org.testng.IHookable;
import org.testng.ITestListener;
import org.testng.ITestResult;
import teach.me.skills.BaseTest;

import java.io.ByteArrayInputStream;

import static teach.me.skills.driver_manger.DriverManager.getDriver;

//public class AllureTestNgListener implements IHookable {

//    @Override
//    public void run(IHookCallBack callBack, ITestResult testResult) {
//        // Запускаем сам тест
//        callBack.runTestMethod(testResult);
//
//        // Если после выполнения тест упал (выбросил исключение) — сразу делаем скриншот
//        if (testResult.getThrowable() != null) {
//            WebDriver driver = BaseTest.getDriver();
//            if (driver != null) {
//                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//                Allure.addAttachment(
//                        "Скриншот при падении",
//                        "image/png",
//                        new ByteArrayInputStream(screenshot),
//                        ".png"
//                );
//            }
//        }
//    }

public class AllureTestNgListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        attachScreenshot();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Полезно, если тест пропустился из-за падения @BeforeMethod (например, ERR_NAME_NOT_RESOLVED)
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
