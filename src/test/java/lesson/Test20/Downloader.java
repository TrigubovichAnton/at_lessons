package lesson.Test20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Downloader {

    ChromeDriver driver;
    File downloadFile;

    String fileName = "1102__________.png";

    @BeforeMethod
    public void open() {
        String relativePath = "src/test/resources/downloads";
        File downloads = new File(relativePath);
        System.out.println(downloads.getAbsolutePath());
        downloads.getAbsolutePath();
        downloadFile = new File(downloads, fileName);

        if (downloadFile.exists()) {
            downloadFile.delete();
        }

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
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void loading() {
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//*[@href='download/" + fileName + "']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(d -> downloadFile.exists() && downloadFile.length() > 0);

        driver.get("https://the-internet.herokuapp.com/upload");
        driver.findElement(By.id("file-upload")).sendKeys(downloadFile.getAbsolutePath());
        driver.findElement(By.id("file-submit")).click();

        WebElement header = driver.findElement(By.tagName("h3"));
        Assert.assertEquals(header.getText(), "File Uploaded!", "Фраза об успешной загрузке не появился");

        String uploadedFileName = driver.findElement(By.id("uploaded-files")).getText().trim();
        Assert.assertEquals(uploadedFileName, fileName, "Название загруженного файла не совпадает с ожидаемым");
    }

    @AfterMethod(alwaysRun = true)
    public void clothe() {
        if (driver != null) {
            driver.quit();
        }
    }

}
