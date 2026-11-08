package lesson20test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Lesson20test {
    ChromeDriver driver;

    @BeforeTest
    public void beforetest() {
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
    }

    @Test
    public void Teest() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
        driver.findElement(By.xpath("//*[@id='content']/div/a[1]")).click();
        driver.findElement(By.xpath("//*[@id='start']/button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[text()='Hello World!']"), "Hello World!"));
        WebElement text = driver.findElement(By.xpath("//*[text()='Hello World!']"));
        Assert.assertEquals(text.getText(), "Hello World!", "error");
    }

    @Test
    public void Test1() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        WebElement element = driver.findElement(By.xpath("//*[@type='text']"));
        Assert.assertFalse(element.isEnabled(), "error");
        driver.findElement(By.xpath("(//*[@type='button'])[2]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[@id='message']"), "It's enabled!"));
        WebElement inputText = driver.findElement(By.xpath("//*[@type='text']"));
        inputText.sendKeys("12345");
        Assert.assertEquals(inputText.getAttribute("value"), "12345", "error");
    }

    @Test
    public void iframeTest() {
        driver.get("https://the-internet.herokuapp.com/iframe");
        driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
        System.out.println(driver.findElement(By.id("tinymce")).getText());
        driver.switchTo().defaultContent();
        System.out.println(driver.findElement(By.cssSelector(".example h3")).getText());
    }

    @Test
    public void download() {
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//*[@href='download/01.jpg']")).click();
    }


}
