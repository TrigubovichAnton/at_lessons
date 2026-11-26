package teach.me.skills.ui.tests.lesson18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Lesson18Test {

    @Test
    public void locatorsTest() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

//        WebElement elementById = driver.findElement(By.id("elementId"));
//        WebElement elementByName = driver.findElement(By.name("elementName"));
//        WebElement elementByClassName = driver.findElement(By.className("className"));
//        WebElement elementByTagName = driver.findElement(By.tagName("tagName"));
//
//        WebElement elementByIdCss = driver.findElement(By.cssSelector("#elementId"));
//1)
//        o .class1.class2
//        o .class1 .class2   ----- element -> element
//        o tagname.class
//        o [attribute=value]

//2)
//        o [attribute~=value] - поиск по частичному совпадению через пробел
//        o [attribute|=value] - поиск по части атрибута после которого идет '-' (тире)
//        o [attribute^=value] - поиск по началу атрибута
//        o [attribute$=value] - поиск по окончанию атрибута
//        o [attribute*=value] - поиск по частичному совпадению
//        //*[contains(@attribute,value)] - //*[contains(@id,'elementId')]
//        //*[starts-with(@attribute,value)] - //*[start-with(@id,'elem')] || //*[substring-after(@id,'elem')]
//        //*[substring-before(@attribute,value)] - //*[substring-before(@id,'tId')]

//3) Поиск по позиции (ТОЛЬКО внутри одного элемента)
//      .className:first-of-type            Поиск первого элемента //br[1]
//      .className:last-of-type             Поиск последнего элемента //br[last()]
//      .className:nth-of-type(1)           Поиск по индексу //br[3]
//      .className:nth-last-of-type(1)      Поиск по индексу с конца //br[last()]

// Поиск по тексту
//        //*[text()='secret']
//        //*[contains(text(),'secret')]

// Поиск вверх по древу html
//        //div/.. - найти родителя div
//        //div/ancestor::* - найти все элементы выше div
        driver.quit();
    }
}
