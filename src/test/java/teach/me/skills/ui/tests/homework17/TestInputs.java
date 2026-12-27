package teach.me.skills.ui.tests.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест числового поля ввода на https://the-internet.herokuapp.com/inputs
 *
 * ПРАВКИ (что изменено и почему):
 * Исходный тест проверял, что ввод нецифровых символов не меняет значение (оставляет пустую строку ""),
 * но после ввода буквы дополнительно отправлял Keys.ARROW_DOWN / Keys.ARROW_UP и требовал значение "".
 * В Chrome нажатие стрелок в пустом числовом поле (<input type="number">) АВТОМАТИЧЕСКИ заполняет значение:
 *   - ARROW_DOWN -> "-1"
 *   - ARROW_UP   -> "1"
 * поэтому проверка assertEquals(actualResult, "") падала с "expected [] but found [-1]".
 *
 * Исправление:
 *   1. Проверки "буква не вводится" оставляем БЕЗ дополнительных нажатий стрелок,
 *      чтобы проверять чистый факт отклонения нецифрового символа (значение остаётся пустым).
 *   2. После каждой проверки очищаем поле (clear()).
 *   3. Сохранена финальная проверка, что цифра "5" вводится и отображается как "5".
 *   4. Убрана нерабочая ветка с Keys.ARROW_*, удалён неактуальный комментарий и неиспользуемые импорты.
 */
public class TestInputs extends BaseTest {
    @Test
    public void inputsTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/inputs']"));
        link.click();

        WebElement inputField = getDriver().findElement(By.tagName("input"));
        String actualResult;

        // Буква в верхнем регистре не должна попадать в числовое поле.
        // ПРАВКА: убран Keys.ARROW_DOWN — в Chrome он заполняет пустое числовое поле значением "-1".
        inputField.sendKeys("A");
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "", "Строка принимает только цифры");
        inputField.clear();

        // Буква в нижнем регистре не должна попадать в числовое поле.
        // ПРАВКА: убран Keys.ARROW_UP — в Chrome он заполняет пустое числовое поле значением "1".
        inputField.sendKeys("a");
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "", "Строка принимает только цифры");
        inputField.clear();

        // Цифра должна вводиться.
        inputField.sendKeys("5");
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "5", "Строка принимает только цифры");
    }
}
