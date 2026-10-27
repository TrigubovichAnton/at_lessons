package tach.me.skills.homework16.javarush;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class JavarashMainPage {
    ChromeDriver driver;
    ArrayList<String> listFastFilter = new ArrayList<>();

    @BeforeMethod
    public void openBrowser() {
//        ChromeOptions chromeOptions = new ChromeOptions();
//        chromeOptions.addArguments("--headless=new");
        driver = new ChromeDriver();
        driver.manage().window().maximize(); //открыть окно на весь экран
        driver.get("https://javarush.com/");
    }

    @Test(testName = "Проверка названий быстрого фильтра в header")
    public void checkMainPage() {
        listFastFilter.add("О курсах");
        listFastFilter.add("Особенности");
        listFastFilter.add("Формат обучения");
        listFastFilter.add("Отзывы");
        listFastFilter.add("Наши выпускники");

        //Циклом проходим по всем элементам из ArrayList
        for (int index = 0; index < listFastFilter.size(); index++) {
            String expectedResult = listFastFilter.get(index);
            //в xpath подставляем текст элемента
            String actualResult = driver.findElement(By.xpath("//div[@id='header']//a[contains(text(), \'" + expectedResult + "\')]")).getText();
            Assert.assertEquals(expectedResult, actualResult);
        }
    }

    @Test(testName = "Проверка перехода в рездел 'Курсы'")
    public void goToEducation() {
        String elementLinnkEducation = "//div[contains(text(), 'Курсы')]";
        driver.findElement(By.xpath(elementLinnkEducation)).isDisplayed();
        driver.findElement(By.xpath(elementLinnkEducation)).click();
        driver.findElement(By.xpath("//div/span[contains(text(), 'Курсы программирования')]")).isDisplayed();
        String expextedResult = driver.findElement(By.xpath("//div/h1")).getText();
        String actualResult = "Курсы программирования\n" +
                "от платформы JavaRush";

        Assert.assertEquals(expextedResult, actualResult);
    }

    @Test(testName = "Проверка названий быстрого фильтра в header путем сравнения коллекций")
    public void checkMainPageFromEquals() {
        ArrayList<String> actualResultList = new ArrayList<>();
        ArrayList<String> expectedResultList = new ArrayList<>();
        actualResultList.add("О курсах");
        actualResultList.add("Особенности");
        actualResultList.add("Формат обучения");
        actualResultList.add("Отзывы");
        actualResultList.add("Наши выпускники");

        //Циклом проходим по всем элементам из ArrayList
        for (int index = 0; index < actualResultList.size(); index++) {
            String expectedResult = actualResultList.get(index);
            //в xpath подставляем текст элемента
            expectedResultList.add(driver.findElement(By.xpath("//div[@id='header']//a[contains(text(), \'" + expectedResult + "\')]")).getText());
        }
        boolean isEquals = actualResultList.equals(expectedResultList);
        Assert.assertEquals(isEquals, true, "Коллекции не равны");

    }
    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
