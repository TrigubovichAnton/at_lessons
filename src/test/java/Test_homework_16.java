import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test_homework_16 {
    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://yandex.by");
    }



    @Test(testName = "Поиск на русском языке")
    public void russianSearchTest() {
        String expectedText = "/search?";
        driver.findElement(By.xpath("//*[@id=\"text\"]")).sendKeys("погода в Минске", Keys.ENTER);
        String result = driver.getCurrentUrl();
        Assert.assertEquals(result.contains("/search/"), true, "После отправки запроса должна открыться страница поиска"
        );

    }
}
