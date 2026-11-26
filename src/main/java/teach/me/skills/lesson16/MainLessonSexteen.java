package teach.me.skills.lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MainLessonSexteen {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
        String heading = driver.findElement(new By.ByClassName("heading")).getText();

        driver.findElement(By.xpath("//*[text() = 'Add/Remove Elements']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Delete']")).click();
        driver.navigate().back();
        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("1234");
        driver.findElement(By.id("target")).sendKeys(Keys.BACK_SPACE);
        driver.quit();
        System.out.println(heading);
    }
}
