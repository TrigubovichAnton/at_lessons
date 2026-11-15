package teach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
//        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver");

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.getCurrentUrl();
        String heading = driver.findElement(new By.ByClassName("heading")).getText();
        System.out.println(heading);
        driver.findElement(By.xpath("//*[text() = 'Add/Remove Elements']")).click();
        driver.findElement(By.xpath("//*[text() = 'Add Element']")).click();
        driver.findElement(By.xpath("//*[text() = 'Delete']")).click();
        driver.navigate().back();
        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123qweasd",Keys.BACK_SPACE);
//        driver.findElement(By.id("target")).sendKeys(Keys.BACK_SPACE,Keys.BACK_SPACE);
        driver.quit();
    }
}