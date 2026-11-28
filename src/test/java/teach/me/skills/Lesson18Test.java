package teach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Lesson18Test {

    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test
    public void locatorsTest() {
        WebElement elementById = driver.findElement(By.id("user-name"));
        WebElement elementByName = driver.findElement(By.name("user-name"));
        WebElement elementByClassName = driver.findElement(By.className("login_logo"));
        WebElement elementByTagName = driver.findElement(By.tagName("input"));

        WebElement elementByTwoClasses = driver.findElement(By.cssSelector(".input_error.form_input"));
        WebElement elementByNestedClasses = driver.findElement(By.cssSelector(".login_wrapper .login_logo"));
        WebElement elementByTagAndClass = driver.findElement(By.cssSelector("input.form_input"));
        WebElement elementByAttribute = driver.findElement(By.cssSelector("[data-test='username']"));
    }
}