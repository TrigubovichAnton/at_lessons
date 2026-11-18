package teach.me.skills.lesson20;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;

public class UploadTest {

    ChromeDriver driver;
    File file = new File("C:\\Users\\TempUser\\IdeaProjects\\at_lessons\\src\\test\\resources\\downloads\\some-file.txt");

    @Test
    public void upload() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");

        driver.findElement(By.id("file-upload")).sendKeys(file.getAbsolutePath());
        driver.findElement(By.id("file-submit")).click();


        String title = driver.findElement(By.tagName("h3")).getText();
        String uploadedName = driver.findElement(By.id("uploaded-files")).getText();

        Assert.assertEquals(title, "File Uploaded!", "Ожидаемый заголовок - File Uploaded!");
        Assert.assertEquals(uploadedName, file.getName(), "Ожидаемое имя загруженного файла: " + file.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        driver.quit();
    }
}