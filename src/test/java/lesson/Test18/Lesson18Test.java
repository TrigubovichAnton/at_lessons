package lesson.Test18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Lesson18Test {


    @Test
    public void lokatorTest(){
        ChromeDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://www.saucedemo.com/");

        WebElement elementById = chromeDriver.findElement(By.id("root"));
        WebElement elementByName = chromeDriver.findElement(By.name("password"));
        WebElement elementByClassName = chromeDriver.findElement(By.className("error-message-container"));
        WebElement elementByTagNames = chromeDriver.findElement(By.tagName("input"));

        WebElement elementByClass2Name = chromeDriver.findElement(By.cssSelector(".login_wrapper-inner .form_column"));
        WebElement elementByClass2aName = chromeDriver.findElement(By.cssSelector(".input_error.form_input"));
        WebElement elementByTagName = chromeDriver.findElement(By.cssSelector("input.form_input"));
        WebElement elementByAttribute = chromeDriver.findElement(By.cssSelector("[data-test='login-container']"));

        WebElement elementByCssTilda = chromeDriver.findElement(By.cssSelector("[class~='input_error']"));
        WebElement elementByCssTire = chromeDriver.findElement(By.cssSelector("[class|='submit']"));
        WebElement elementByCssT = chromeDriver.findElement(By.cssSelector("[class^='input']"));
        WebElement elementByCss$ = chromeDriver.findElement(By.cssSelector("[class$='wrap']"));
        WebElement elementByCss8 = chromeDriver.findElement(By.cssSelector("[class*='container']"));

        WebElement elementByIdX = chromeDriver.findElement(By.xpath("//div[@id= 'root']"));
        WebElement elementByNameX = chromeDriver.findElement(By.xpath("//input[@id= 'password']"));
        WebElement elementByClassNameX = chromeDriver.findElement(By.xpath("//div[@class= 'error-message-container']"));
        WebElement elementByTagNamesX = chromeDriver.findElement(By.xpath("//input[@class= 'input_error form_input']"));

        elementById.isDisplayed();
        elementByName.isDisplayed();
        elementByClassName.isDisplayed();

        chromeDriver.quit();


    }

}
