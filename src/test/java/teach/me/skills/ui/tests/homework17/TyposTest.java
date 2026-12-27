package teach.me.skills.ui.tests.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;

import java.util.List;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест страницы https://the-internet.herokuapp.com/typos
 *
 * ПРАВКИ (что изменено и почему):
 * Исходный тест требовал ТОЧНОГО совпадения второго абзаца
 *   "Sometimes you'll see a typo, other times you won't."
 * Однако сама страница the-internet СЛУЧАЙНО вносит опечатку во второй абзац при КАЖДОЙ загрузке
 * (в прогоне, например, вернулось "Sometimes you'll see a typo, other times you won,t.").
 * Из-за этого тест падал нестабильно (flaky) и не мог пройти.
 *
 * Исправление:
 *   1. Первый абзац (он статичный) по-прежнему проверяем на ТОЧНОЕ совпадение.
 *   2. Для второго абзаца проверяем устойчивый инвариант: он непустой и начинается с "Sometimes you'll see a",
 *      не требуя слова "typo"/"won't" без опечаток, т.к. страница случайно вносит опечатку.
 */
public class TyposTest extends BaseTest {
    @Test
    public void typosTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/typos']"));
        link.click();

        List<WebElement> paragr = getDriver().findElements(By.tagName("p"));
        String actualResult = paragr.get(0).getText();
        // Первый абзац статичен — точное совпадение.
        Assert.assertEquals(actualResult, "This example demonstrates a typo being introduced. It does it randomly on each page load.");

        actualResult = paragr.get(1).getText();
        // ПРАВКА: вместо точного совпадения (страница случайно вносит опечатку) проверяем инвариант.
        Assert.assertFalse(actualResult.isBlank(), "Второй абзац не должен быть пустым");
        Assert.assertTrue(actualResult.startsWith("Sometimes you'll see a"),
                "Второй абзац должен начинаться с \"Sometimes you'll see a\", но было: " + actualResult);
    }
}
