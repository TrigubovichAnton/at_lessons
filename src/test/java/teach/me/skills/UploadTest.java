package teach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class UploadTest {

    ChromeDriver driver;

    File file = new File("C:\\Users\\TempUser\\Desktop\\Bug_report.txt");

    @Test
    public void upload() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");

        driver.findElement(By.id("file-upload")).sendKeys(file.getAbsolutePath());
        driver.findElement(By.id("file-submit")).click();


        String title = driver.findElement(By.tagName("h3")).getText();
        String uploadedName = driver.findElement(By.id("uploaded-files")).getText();

        Assert.assertEquals(title, "File Uploaded!", "Файл не загрузился");
        Assert.assertEquals(uploadedName, file.getName(), "Загрузился не тот файл");
    }
}