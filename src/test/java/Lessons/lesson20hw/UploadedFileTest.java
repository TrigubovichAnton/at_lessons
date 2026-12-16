package Lessons.lesson20hw;

import Lessons.Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v154.filesystem.model.File;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;


public class UploadedFileTest extends BaseTest {



    @Test
    public void uploadFileTest(){

        WebDriver driver;

        Path file = Paths.get( "C:/Users/user/Downloads/hello.txt").toAbsolutePath();

        Assert.assertTrue(Files.exists(file), "Файл для загрузки не найден");

        openPage("https://the-internet.herokuapp.com/upload");

        WebElement uploadInput = getDriver().findElement(By.id("file-upload"));

        uploadInput.sendKeys(file.toString());

        getDriver().findElement(By.id("file-submit")).click();

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement uploadedMessage = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//*[text() = 'File Uploaded!']")));

        Assert.assertEquals(uploadedMessage.getText(), "File Uploaded!", "Нужный файл не был загружен");
    }
}
