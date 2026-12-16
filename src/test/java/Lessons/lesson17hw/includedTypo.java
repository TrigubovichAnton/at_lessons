package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class includedTypo {

    @Test
    public void includedTypoTest(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/typos");

        WebElement paragraph = driver.findElements(By.tagName("p")).get(1);
        String text = paragraph.getText();

        if(text.contains(" won,t")){
            System.out.println("Опечатка обнаружена");
        }else{
            System.out.println("Опечатки нет");
        }

        Assert.assertTrue(text.contains(" won,t."), "Опечатка присутствует");


    }
}
