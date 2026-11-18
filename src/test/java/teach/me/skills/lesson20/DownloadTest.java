package teach.me.skills.lesson20;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DownloadTest {

    String FILE_NAME = "some-file.txt";
    String DOWNLOAD_DIR = System.getProperty("user.dir")
            + File.separator + "src" + File.separator + "test"
            + File.separator + "resources" + File.separator + "downloads";

    ChromeDriver driver;

    @Test
    public void downloadTest() {
//        без этого скачается просто в загрузки
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", DOWNLOAD_DIR);
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//*[contains(@href,'" + FILE_NAME + "')]")).click();

        File file = new File(DOWNLOAD_DIR, FILE_NAME);
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> file.exists());


        Assert.assertTrue(file.exists(), "Файл не скачался");
        Assert.assertEquals(file.getName(), FILE_NAME, "Скачан не тот файл");

    }

    @AfterMethod(alwaysRun = true)
    public void delete() {
        driver.quit();

        // удаляем скачанный файл
        File file = new File(DOWNLOAD_DIR, FILE_NAME);
        if (file.exists()) {
            file.delete();
        }
    }
}