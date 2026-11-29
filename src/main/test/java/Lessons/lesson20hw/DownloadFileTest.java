package Lessons.lesson20hw;

import Lessons.Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class DownloadFileTest extends BaseTest {

   @Test()
   public void downloadTest() {

       // Path file = Paths.get( "C:/Users/user/IdeaProjects/at_lessons/src/test/resources/downloads","sample.pdf").toAbsolutePath();

        getDriver().get("https://the-internet.herokuapp.com/download");

  //      WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
    //    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='sample.pdf']"))).click();


     //   getDriver().findElement(By.xpath("//a[text()='hallo.txt']")).click();

   //     WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
  //      wait.until(driver -> Files.exists(file) && file.toFile().length() > 0);

    //    Assert.assertTrue(Files.exists(file), "Загруженный файл не найден");




    }
}