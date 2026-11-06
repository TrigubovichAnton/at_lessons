package lesson_18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Search {

    @Test
            public void searchElements(){


    ChromeDriver driver = new ChromeDriver();
    driver.get("https://www.saucedemo.com/");

    WebElement elementById = driver.findElement(By.id("login_credentials"));
    WebElement elementByName = driver.findElement(By.name("viewport"));
    WebElement elementByClassname = driver.findElement(By.className("login_container"));
    WebElement elementByTagName = driver.findElement(By.tagName("link"));
    WebElement elementByClasses = driver.findElement(By.cssSelector("form[aria-label= 'login']"));
    WebElement elementByCssID = driver.findElement(By.cssSelector("#login-button"));
    WebElement elementByCss1 = driver.findElement(By.cssSelector("[class| =' form']"));
    WebElement elementByCss2 = driver.findElement(By.cssSelector("[class≈= 'form_input']"));
        WebElement elementByCss3 = driver.findElement(By.cssSelector("[id^=' user']"));
        WebElement elementByCss4 = driver.findElement(By.cssSelector(" [id$='name']"));
        WebElement elementByCss5 = driver.findElement(By.cssSelector("[id*='name']"));
WebElement elementByXpath1 = driver.findElement(By.xpath("//div[@id='root']"));
WebElement elementByXpath2 = driver.findElement(By.xpath("//div[@class='login_logo']']"));
WebElement elementByXpath3 = driver.findElement(By.xpath("//div[@class='login_logo']']"));









    }
}
