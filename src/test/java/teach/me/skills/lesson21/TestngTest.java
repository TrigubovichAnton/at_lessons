package teach.me.skills.lesson21;

import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Random;

public class TestngTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class");
    }

    @BeforeGroups(groups = {"smoke","API","UI"})
    public void beforeGroups() {
        System.out.println("Before Groups");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method");
    }


    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method");
    }

    @AfterGroups(groups = "smoke")
    public void afterGroups() {
        System.out.println("After Groups");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test");
    }

    @AfterSuite
    public static void afterSuite() {
        System.out.println("After Suite");
    }

    @Test(testName = "Стандартный тест", description = "Простой тест с базовыми проверками", groups = "smoke")
    public void standardTest() {
//        String hello = "Hello world";
//        System.out.println(hello);
//        Assert.assertTrue(false);
        System.out.println(System.getProperty("baseUrl"));
    }

    @Test(dependsOnMethods = {"standardTest"}, alwaysRun = true)
    public void dependentTest() {
        System.out.println("TestNG: Этот тест зависит от успешности standardTest");
    }

    @Test(enabled = false, description = "Демонстрация отключенного теста")
    public void skippedTest() {
        // Этот тест не будет запущен
    }

    @Test(groups = {"functional", "smoke"})
    public void groupedTest() {
        System.out.println("TestNG: Тест, принадлежащий к группам");
    }

    @Test(expectedExceptions = ArithmeticException.class, expectedExceptionsMessageRegExp = "/ by zero")
    public void exceptionTesting() {
        int result = 1 / 0;
    }

    @Test(timeOut = 100) // Таймаут в миллисекундах
    public void timeoutTesting() throws InterruptedException {
        // Код упадет, если будет выполняться дольше 100 мс
        Thread.sleep(10);
    }

    @Test(groups = "smoke")
    @Parameters({"browserName"}) // Пример получения параметров из testng.xml
    public void parameterFromXmlTest(@Optional("chrome") String browser) {
        System.out.println("====== РАБОТАЕТ: Тест 2 (Параметр из XML) -> " + browser + " ======");
        Assert.assertNotNull(browser);
    }

    @Test(invocationCount = 10, threadPoolSize = 3)
    public void loadTestEndpoint() {
        System.out.println("Поток: " + Thread.currentThread().getId());

    }

    @Test(retryAnalyzer = teach.me.skills.lesson21.RetryListener.class)
    public void flakyFlakyTest() {
        // Если тут упадет Asset, TestNG попробует запустить метод еще до 3 раз
        Random random = new Random();
        Assert.assertTrue(random.nextBoolean());
//        Hamcrest и AssertJ
    }

    @Test(dataProvider = "dataProviderName")
    public void dataProviderTest(String data) {
        System.out.println(data);
    }

    @DataProvider(name = "dataProviderName")
    public Object[][] dataProvider() {
        return new Object[][]{
                {"Hello world"},
                {"My text"},
                {"Data provider"}
        };
    }

    @Test(dataProvider = "dataProviderUsernameAndaPassword")
    public void dataProviderUsernameAndPasswordTest(String userName,String password) {
        System.out.println(userName);
        System.out.println(password);
    }

    @DataProvider(name = "dataProviderUsernameAndaPassword")
    public Object[][] dataUsernameAndPassword() {
        return new Object[][]{
                {"standard_user","secret_sauce"},
                {"locked_out_user","secret_sauce"},
                {"problem_user","secret_sauce"}
        };
    }
}
