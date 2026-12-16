import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import java.util.List;

public class homework_17 {

    @Test
    public void addRemoveElementsTest() {

        FirefoxDriver driver = new FirefoxDriver();

        driver.get("http://the-internet.herokuapp.com/add_remove_elements/");

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        int deleteButtons = driver.findElements(By.xpath("//button[text()='Delete']")).size();


        driver.quit();
    }


    @Test
    public void checkboxesTest() {

        FirefoxDriver driver = new FirefoxDriver();

        driver.get("http://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

        if (!checkboxes.get(0).isSelected()) {
            System.out.println("Первый чекбокс не отмечен");
        } else {
            System.out.println("Ошибка: первый чекбокс уже отмечен");
        }

        checkboxes.get(0).click();

        if (checkboxes.get(0).isSelected()) {
            System.out.println("Первый чекбокс отмечен");
        } else {
            System.out.println("Ошибка: первый чекбокс не отмечен");
        }
        if (checkboxes.get(1).isSelected()) {
            System.out.println("Второй чекбокс отмечен");
        } else {
            System.out.println("Ошибка: второй чекбокс не отмечен");
        }

        checkboxes.get(1).click();

        if (!checkboxes.get(1).isSelected()) {
            System.out.println("Второй чекбокс снят");
        } else {
            System.out.println("Ошибка: второй чекбокс всё ещё отмечен");
        }

        driver.quit();
    }


    @Test
    public void dropdownTest() {

        FirefoxDriver driver = new FirefoxDriver();

        driver.get("http://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(dropdownElement);

        List<WebElement> options = dropdown.getOptions();

        if (options.size() == 3) {
            System.out.println("Все варианты найдены");
        } else {
            System.out.println("Ошибка: количество вариантов неправильное");
        }

        dropdown.selectByVisibleText("Option 1");

        if (dropdown.getFirstSelectedOption().getText().equals("Option 1")) {
            System.out.println("Option 1 выбран");
        } else {
            System.out.println("Ошибка выбора Option 1");
        }



        dropdown.selectByVisibleText("Option 2");

        if (dropdown.getFirstSelectedOption().getText().equals("Option 2")) {
            System.out.println("Option 2 выбран");
        } else {
            System.out.println("Ошибка выбора Option 2");
        }

        driver.quit();
    }


}
