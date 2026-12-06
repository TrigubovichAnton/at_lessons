/**
 * Демонстрация локаторов Selenium на saucedemo.com.
 *
 * ПРАВКА: было "package tach.me.skills.lesson18;" (опечатка в названии пакета, "tach" вместо "teach"),
 * не совпадавшая с реальным путём исходника teach/me/skills/lesson18. Исправлено на "teach.me.skills.lesson18".
 *
 * Примечание: класс назван Lesson18 (не *Test), поэтому по умолчанию Surefire его не подхватывает.
 * Тест не содержит assert-проверок (только поиск элементов); использует отдельный ChromeDriver и закрывает его.
 */
package teach.me.skills.ui.tests.lesson18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Lesson18 {
    @Test
    public void locatorTest(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        WebElement elementById = driver.findElement(By.id("user-name"));
        WebElement elementByName = driver.findElement(By.name("user-name"));
        WebElement elementByClassName = driver.findElement(By.cssSelector(".input_error.form_input"));
        WebElement elementByTagName = driver.findElement(By.tagName("form"));

        WebElement elementByIdCss = driver.findElement(By.cssSelector("#user-name"));
        WebElement elementByNameCss = driver.findElement(By.cssSelector("[name='user-name']"));
        WebElement elementByClassCss = driver.findElement(By.cssSelector(".input_error.form_input"));
        WebElement elementByTagNameCss = driver.findElement(By.cssSelector("form"));

        WebElement elementByClassClass1 = driver.findElement(By.cssSelector(".input_error.form_input"));
        WebElement elementByClassClass2 = driver.findElement(By.cssSelector(".login-box .error-message-container"));
        WebElement elementByTagClass = driver.findElement(By.cssSelector("div.login_credentials_wrap"));
        WebElement elementByAttributeLogin = driver.findElement(By.cssSelector("[value='Login']"));

        WebElement elementByAttributeValue1 = driver.findElement(By.cssSelector("[class~='input_error']"));
        WebElement elementByAttributeValue2 = driver.findElement(By.cssSelector("[class|='login']"));
        WebElement elementByAttributeValue3 = driver.findElement(By.cssSelector("[class^='login']"));
        WebElement elementByAttributeValue4 = driver.findElement(By.cssSelector("[class$='box']"));
        WebElement elementByAttributeValue5 = driver.findElement(By.cssSelector("[class*='in-bo']"));

        WebElement elementByIdXpath = driver.findElement(By.xpath("//input[@id='user-name']"));
        WebElement elementByNameXpath = driver.findElement(By.xpath("//input[@name='user-name']"));
        WebElement elementByClassNameXpath = driver.findElement(By.xpath("//input[@class='input_error form_input']"));
        WebElement elementByTagNameXpath = driver.findElement(By.xpath("//form"));

        elementByIdXpath.isDisplayed();
        elementByNameXpath.isDisplayed();
        elementByClassNameXpath.isDisplayed();
        elementByTagNameXpath.isDisplayed();

//        elementByAttributeValue1.isDisplayed();
//        elementByAttributeValue2.isDisplayed();
//        elementByAttributeValue3.isDisplayed();
//        elementByAttributeValue4.isDisplayed();
//        elementByAttributeValue5.isDisplayed();


//        elementById.isDisplayed();
//        elementByName.isDisplayed();
//        elementByClassName.isDisplayed();
//        elementByTagName.isDisplayed();

//        elementByIdCss.isDisplayed();
//        elementByNameCss.isDisplayed();
//        elementByClassCss.isDisplayed();
//        elementByTagNameCss.isDisplayed();

//        elementByClassClass1.isDisplayed();
//        elementByClassClass2.isDisplayed();
//        elementByTagClass.isDisplayed();
//        elementByAttributeLogin.isDisplayed();

        driver.quit();
    }
}
