package lesson.Test20;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Downloader {

    ChromeDriver driver;

    @BeforeMethod
    public void open() {

        String relativePath = "src/test/resources/downloads";

        File downloads = new File(relativePath);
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
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver = new ChromeDriver();
    }

    @Test
    public void loading() {
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//*[@href='download/01.jpg']")).click();
    }

    @AfterMethod
    public void clothe() {
        driver.quit();
    }

}
