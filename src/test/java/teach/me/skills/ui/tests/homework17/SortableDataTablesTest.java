package teach.me.skills.ui.tests.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

public class SortableDataTablesTest extends BaseTest {
    @Test
    public void sortableDataTables(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/tables']"));
        link.click();
        WebElement firstTableFirstColSecRow = getDriver().findElement(By.xpath("//*[@id='table1']//tr[2]/td[1]"));
        String actualResilt;
        actualResilt = firstTableFirstColSecRow.getText();
        Assert.assertEquals(actualResilt, "Bach");

        WebElement firstTableSectColSecRow = getDriver().findElement(By.xpath("//*[@id='table1']//tr[2]/td[2]"));
        actualResilt = firstTableSectColSecRow.getText();
        Assert.assertEquals(actualResilt, "Frank");

        WebElement firstTableSixColForRow = getDriver().findElement(By.xpath("//*[@id='table1']//tr[4]/td[6]/a[1]"));
        actualResilt = firstTableSixColForRow.getText();
        Assert.assertEquals(actualResilt, "edit");

        WebElement secondTableThreeColTwoRow = getDriver().findElement(By.xpath("//*[@id='table2']//tr[3]/td[3]"));
        actualResilt = secondTableThreeColTwoRow.getText();
        Assert.assertEquals(actualResilt, "jdoe@hotmail.com");

    }
}
