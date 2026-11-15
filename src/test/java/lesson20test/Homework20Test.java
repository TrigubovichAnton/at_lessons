package lesson20test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Homework20Test {
    ChromeDriver driver;
    File downloadFile;

    @BeforeTest
    public void beforetest() {
        String relativePath = "src/test/resources/downloads";
        String fileName = "1102__________.png";
        File downloads = new File(relativePath);
        downloadFile = new File(relativePath + "/" + fileName);
        System.out.println(downloads.getAbsolutePath());
        downloads.getAbsolutePath();
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("download.default_directory", downloads.getAbsolutePath());
        expOptions.put("download.prompt_for_download", false);
        expOptions.put("download.directory_upgrade", true);
        expOptions.put("plugins.always_open_pdf_externally", true);
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
        @Test
        public void download() throws InterruptedException {
            driver.get("https://the-internet.herokuapp.com/download");
            driver.findElement(By.xpath("//*[@href='download/1102__________.png']")).click();
            int timeout = 10;
            while (!downloadFile.exists() && timeout > 0){
                Thread.sleep(1000);
                timeout--;
            }
            Assert.assertTrue(downloadFile.exists(),"Файл не был скачан");
        }
        @Test
        public void uploadTest(){
        driver.get("https://the-internet.herokuapp.com/upload");
        File uploadFile = new File(downloadFile.toURI());
        driver.findElement(By.id("file-upload")).sendKeys(uploadFile.getAbsolutePath());
        driver.findElement(By.id("file-submit")).click();
        WebElement text = driver.findElement(By.xpath("//*[text()='File Uploaded!']"));
        String actualText = text.getText();
Assert.assertEquals(actualText,"File Uploaded!","Файл не загружен");
        }
}
