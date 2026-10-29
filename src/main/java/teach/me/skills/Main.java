package teach.me.skills;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//*[ text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("1234frebtgn", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();
        driver.quit();

    }
}