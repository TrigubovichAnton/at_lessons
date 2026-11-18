package teach.me.skills.lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class Homework16 {
        ChromeDriver driver;

        @BeforeMethod
        public void init() {
            driver = new ChromeDriver();
            driver.get("https://www.kinopoisk.ru/");
        }

        @AfterMethod
        public void closeBrowser() {
            driver.quit();
        }

        @Test(testName = "Поиск фильма по несуществующему названию без авторизации")
        public void searchNonExistingMovie() {

            String expectedText = "К сожалению, по вашему запросу ничего не найдено...";

            driver.findElement(By.cssSelector("*[placeholder= 'Фильмы, сериалы, персоны']")).sendKeys("vfghdhjhkn", Keys.ENTER);

            String result = driver.findElement(By.xpath("//*[contains(text(), 'К сожалению, по вашему запросу ничего не найдено...')]")).getText();
            Assert.assertEquals(result, expectedText, "Проверка Поиска.Должно отображаться сообщение, что ничего не найдено");
        }
    }


