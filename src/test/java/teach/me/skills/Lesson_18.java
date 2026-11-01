package teach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Lesson_18 {

    @Test
    public void locatorsTest() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://saucedemo.com/");

        WebElement elementById = driver.findElement(By.id("root"));
        WebElement elementByName = driver.findElement(By.name("password"));
        WebElement elementByClassName = driver.findElement(By.className("login_logo"));

        WebElement elementByIdCss = driver.findElement(By.cssSelector("#login-button"));
        WebElement elementByNameCss = driver.findElement(By.cssSelector("[name='password']"));
        WebElement elementByClassNameCss = driver.findElement(By.cssSelector(".login_logo"));
        WebElement elementByTagNameCss = driver.findElement(By.cssSelector("input"));

        WebElement elementByClass1 = driver.findElement(By.cssSelector(".submit-button.btn_action"));
        WebElement elementByClass2 = driver.findElement(By.cssSelector("input.submit-button"));
        WebElement elementByTagNameClass = driver.findElement(By.cssSelector(".login_wrapper-inner .form_group"));
        WebElement elementByAtribute = driver.findElement(By.cssSelector("[data-test='username']"));

        WebElement elementSpace = driver.findElement(By.cssSelector("[class~='submit-button']"));
        WebElement elementDash = driver.findElement(By.cssSelector("[data-test|='login']"));
        WebElement elementStart = driver.findElement(By.cssSelector("[placeholder^='Pass']"));
        WebElement elementDollar = driver.findElement(By.cssSelector("[id$='button']"));
        WebElement elementStar = driver.findElement(By.cssSelector("[placeholder*='word']"));

        WebElement elementByIdXpath = driver.findElement(By.xpath("//input[@id='login-button']"));
        WebElement elementByNameXpath = driver.findElement(By.xpath("//input[@name='password']"));
        WebElement elementByClassNameXpath = driver.findElement(By.xpath("//div[@class='login_logo']"));
        WebElement elementByTagNameXpath = driver.findElement(By.xpath("//form"));

        elementById.isDisplayed();
        elementByName.isDisplayed();
        elementByClassName.isDisplayed();

        elementByIdCss.isDisplayed();
        elementByNameCss.isDisplayed();
        elementByClassNameCss.isDisplayed();
        elementByTagNameCss.isDisplayed();
        elementByClass1.isDisplayed();
        elementByClass2.isDisplayed();
        elementByTagNameClass.isDisplayed();
        elementByAtribute.isDisplayed();
        elementSpace.isDisplayed();
        elementDash.isDisplayed();
        elementStart.isDisplayed();
        elementDollar.isDisplayed();
        elementStar.isDisplayed();
        elementByIdXpath.isDisplayed();
        elementByNameXpath.isDisplayed();
        elementByClassNameXpath.isDisplayed();
        elementByTagNameXpath.isDisplayed();
    }

}
