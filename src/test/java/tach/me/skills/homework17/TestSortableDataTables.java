package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestSortableDataTables extends StartStopWebdriver{
    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href='/tables']");
    }

    @AfterTest
    public void stopWebdriver(){
        driver.quit();
    }

    @Test
    public void sortableDataTables(){
        WebElement firstTableFirstColSecRow = driver.findElement(By.xpath("//*[@id='table1']//tr[2]/td[1]"));
        actualResilt = firstTableFirstColSecRow.getText();
        Assert.assertEquals(actualResilt, "Bach");

        WebElement firstTableSectColSecRow = driver.findElement(By.xpath("//*[@id='table1']//tr[2]/td[2]"));
        actualResilt = firstTableSectColSecRow.getText();
        Assert.assertEquals(actualResilt, "Frank");

        WebElement firstTableSixColForRow = driver.findElement(By.xpath("//*[@id='table1']//tr[4]/td[6]/a[1]"));
        actualResilt = firstTableSixColForRow.getText();
        Assert.assertEquals(actualResilt, "edit");

        WebElement secondTableThreeColTwoRow = driver.findElement(By.xpath("//*[@id='table2']//tr[3]/td[3]"));
        actualResilt = secondTableThreeColTwoRow.getText();
        Assert.assertEquals(actualResilt, "jdoe@hotmail.com");

    }
}
