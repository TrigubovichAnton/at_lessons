package lesson.Test16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Lesson16Test {

    ChromeDriver driver;

    @BeforeMethod
    public void init() {
        ChromeOptions cromeOptions = new ChromeOptions();
       // headlessOptions.addArguments("--headless=new--");
        driver = new ChromeDriver(cromeOptions);
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";

        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123qwesd", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, rightText, "Проверка элемента Key Presses. Последняя введенная клавиша должна быть ");

    }

   @Test(testName = "Успешная проверка отработки радио баттонов")
   public void pressRadioButtonSuccess(){
       String expectedDefaultText = "Color: blue, Sport: none";
       String expectedClickText = "Color: red, Sport: tennis";
       driver.findElement(By.xpath("//a[text() = 'Radio Buttons']")).isDisplayed();
       driver.findElement(By.xpath("//a[text() = 'Radio Buttons']")).click();
       String actualDefaultText = driver.findElement(By.id("result")).getText();
       Assert.assertEquals(actualDefaultText, expectedDefaultText);

       driver.findElement(By.id("red")).click();
       driver.findElement(By.xpath("//input[@value='tennis']")).click();
       String actualClicText = driver.findElement(By.id("result")).getText();
       Assert.assertEquals(actualClicText, expectedClickText, "Актуальный результат не соотвтетсвует ожидаемому");
   }
}
