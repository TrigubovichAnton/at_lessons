import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeWork16test {
    ChromeDriver driver;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
    }
    @AfterMethod
    public void closeBroswer(){
        driver.quit();
    }
    @Test(testName = "Поиск города")
    public void searchLocation(){
        driver.get("https://www.gismeteo.by/");
        driver.findElement(By.xpath("//input[@placeholder='Поиск местоположения']")).sendKeys("Минск");
        driver.findElement(By.xpath("(//*[text()='Минск'])[1]")).click();
}
@Test(testName = "Изменение шкалы температуры")
    public void changeDegrees(){
    driver.get("https://www.gismeteo.by/");
    driver.findElement(By.xpath("//button[@class='unauthorized-button']")).click();
        try { Thread.sleep(500);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    driver.findElement(By.xpath("//select[@name='unit-temperature']")).click();
    driver.findElement(By.xpath("//option[@label='°F']")).click();
    driver.findElement(By.xpath("//*[@class='modal-overlay']")).click();
}
}
