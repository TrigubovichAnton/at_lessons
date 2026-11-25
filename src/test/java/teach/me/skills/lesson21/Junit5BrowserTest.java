//package teach.me.skills.lesson21;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.parallel.Execution;
//import org.junit.jupiter.api.parallel.ExecutionMode;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.ValueSource;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class Junit5BrowserTest {
//
//    WebDriver driver = new ChromeDriver();
//
//    @BeforeEach
//    public void init() {
//        driver.get("https://the-internet.herokuapp.com/download");
//    }
//
//    @AfterEach
//    public void closeDriver() {
//        driver.quit();
//    }
//
//    @Execution(ExecutionMode.CONCURRENT)
//    @ParameterizedTest
//    @ValueSource(ints = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10})
//    void testInThreads(int iteration) throws InterruptedException {
//        System.out.println("Итерация " + iteration + " в потоке: " + Thread.currentThread().getName());
//        Thread.sleep(500);
//    }
//}
