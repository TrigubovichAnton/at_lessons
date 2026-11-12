package lesson.Test16;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class homework16Test {

    ChromeDriver driver;

    @BeforeMethod
    public void init() {
        ChromeOptions cromeOptions = new ChromeOptions();
        driver = new ChromeDriver(cromeOptions);
        driver.get("https://www.sharelane.com/cgi-bin/show_book.py?book_id=5");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "отсутствие маскировки пароля")
    public void password(){
        driver.findElement(By.xpath("/html/body/center/table/tbody/tr[3]/td/table/tbody/tr/td[4]/a")).click();

        driver.findElement(By.name("zip_code")).sendKeys("12345");
        driver.findElement(By.xpath("//input[@value= 'Continue']")).click();

        driver.findElement(By.name("password1")).sendKeys("12345");
        driver.findElement(By.name("password2")).sendKeys("12345");
    }

}
