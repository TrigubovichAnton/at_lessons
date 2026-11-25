//package teach.me.skills.lesson25;
//
//import io.qameta.allure.Allure;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.testng.IHookCallBack;
//import org.testng.IHookable;
//import org.testng.ITestResult;
//
//import java.io.ByteArrayInputStream;
//
//import teach.me.skills.BaseTest;
//
//public class AllureTestNgListener implements IHookable {
//
//    @Override
//    public void run(IHookCallBack callBack, ITestResult testResult) {
//        // Запускаем сам тест
//        callBack.runTestMethod(testResult);
//
//        // Если после выполнения тест упал (выбросил исключение) — сразу делаем скриншот
//        if (testResult.getThrowable() != null) {
//            WebDriver driver = getDriver();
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
//}
