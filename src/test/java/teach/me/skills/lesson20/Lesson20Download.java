package teach.me.skills.lesson20;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Lesson20Download {

    private static final String DOWNLOAD_PAGE_URL = "https://the-internet.herokuapp.com/download";
    private static final String FILE_NAME = "1102__________.png";
    private Path downloadedFile;
    private Path partialDownload;

    @Test
    public void downloadFileAndCheckContentTest() throws IOException {
        Path downloadsDirectory = Paths.get("target", "downloads").toAbsolutePath();
        Files.createDirectories(downloadsDirectory);

        downloadedFile = downloadsDirectory.resolve(FILE_NAME);
        Files.deleteIfExists(downloadedFile);
        partialDownload = downloadsDirectory.resolve(FILE_NAME + ".crdownload");
        Files.deleteIfExists(partialDownload);

        ChromeOptions options = new ChromeOptions();
        Map<String, Object> preferences = new HashMap<>();
        preferences.put("download.default_directory", downloadsDirectory.toString());
        preferences.put("download.prompt_for_download", false);
        options.setExperimentalOption("prefs", preferences);

        ChromeDriver driver = new ChromeDriver(options);
        try {
            driver.get(DOWNLOAD_PAGE_URL);
            driver.findElement(By.linkText(FILE_NAME)).click();

            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(webDriver -> Files.exists(downloadedFile) && !Files.exists(partialDownload));

            byte[] fileContent = Files.readAllBytes(downloadedFile);
            Assert.assertTrue(fileContent.length >= 3, "Скачанный файл должен содержать данные");
            int firstByte = fileContent[0] & 0xFF;
            Assert.assertEquals(firstByte, 137, "Файл должен иметь сигнатуру PNG");
            Assert.assertEquals(fileContent[1] & 0xFF, 80, "Файл должен иметь сигнатуру PNG");
            Assert.assertEquals(fileContent[2] & 0xFF, 78, "Файл должен иметь сигнатуру PNG");
        } finally {
            driver.quit();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void deleteDownloadedFile() throws IOException {
        if (downloadedFile != null) {
            Files.deleteIfExists(downloadedFile);
            downloadedFile = null;
        }
        if (partialDownload != null) {
            Files.deleteIfExists(partialDownload);
            partialDownload = null;
        }
    }
}
