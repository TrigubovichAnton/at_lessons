package teach.me.skills.lesson21;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TyposTest {

    @Test(testName = "Тест функционал Typos")
    public void typosTest() {
        ChromeDriver driver = new ChromeDriver();
        String expectedText = "Sometimes you'll see a typo, other times you won't.";

            driver.get("https://the-internet.herokuapp.com/");
            driver.findElement(By.xpath("//*[text() = 'Typos']")).click();
            String actualText = driver.findElements(By.tagName("p")).get(1).getText().trim();

            Assert.assertEquals(actualText, expectedText,
                    "Проверка Typos. Текст абзаца должен соответствовать орфографии");
            driver.quit();
        }
    }
