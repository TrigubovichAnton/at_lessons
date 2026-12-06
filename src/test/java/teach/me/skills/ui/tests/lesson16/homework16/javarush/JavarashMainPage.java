package teach.me.skills.ui.tests.lesson16.homework16.javarush;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class JavarashMainPage {
    ChromeDriver driver;


    @BeforeMethod
    public void openBrowser() {
//        ChromeOptions chromeOptions = new ChromeOptions();
//        chromeOptions.addArguments("--headless=new");
        driver = new ChromeDriver();
        driver.manage().window().maximize(); //открыть окно на весь экран
        driver.get("https://javarush.com/");
    }

    //Метод со списком ожидаемых результатов
    public ArrayList<String> expectedResultList() {
        //Создаем коллецию жидаемых результатов и наполняем ее с помощью add()
        ArrayList<String> expectedResultList = new ArrayList<>();
        expectedResultList.add("О курсах");
        expectedResultList.add("Особенности");
        expectedResultList.add("Формат обучения");
        expectedResultList.add("Отзывы");
        expectedResultList.add("Наши выпускники1");
        return expectedResultList;
    }

    /*
    Метод в котором мы циклом проходим по элементам из коллекции List<WebElement>
    и с помощью метода getText заолняем коллекцмю actualResiltList
     */
    public ArrayList<String> actualResultList() {
        //Создаем коллекцию в которую будем складывать названия элементов, которые будем подучать по интелсу из коллекции listFastFilter
        ArrayList<String> actualResultList = new ArrayList<>();
        //Создаем коллекцию из всех элементов быстрого фильтра
        List<WebElement> listFastFilter = driver.findElements(By.cssSelector(".header__page-nav.svelte-b5iurl li a"));
        //Циклом запилаем текст из элемента
        for (WebElement item : listFastFilter) {
            actualResultList.add(item.getText());
        }
        return actualResultList;
    }

    @Test(testName = "Проверка названий быстрого фильтра в header")
    public void checkMainPage() {
        //Создаем переменную в которую будем складывать ошибки
        int count = 0;
        for (int index = 0; index < expectedResultList().size(); index++) {
            if (!actualResultList().get(index).equals(expectedResultList().get(index))) {
                System.out.println("Actual: " + actualResultList().get(index) + " " + "Expected: " + expectedResultList().get(index));
                count++;
            }
        }
        //Проверяем соответствут ли ожидание нулю
        Assert.assertEquals(count, 0, "Названия всех элементов должны быть равны");
    }

    @Test(testName = "Проверка перехода в рездел 'Курсы'")
    public void goToEducation() {
        String actualResult = "Курсы программирования\n" +
                "от платформы JavaRush";
        WebElement elementLinnkEducation = driver.findElement(By.xpath("//div[contains(text(), 'Курсы')]"));
        elementLinnkEducation.isDisplayed();
        elementLinnkEducation.click();
        driver.findElement(By.xpath("//div/span[contains(text(), 'Курсы программирования')]")).isDisplayed();
        String expextedResult = driver.findElement(By.xpath("//div/h1")).getText();

        Assert.assertEquals(expextedResult, actualResult);
    }

    @Test(testName = "Проверка названий быстрого фильтра в header путем сравнения коллекций")
    public void checkMainPageFromEquals() {
        Assert.assertEquals(actualResultList(), expectedResultList(), "Коллекции должны быть равны");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
