package teach.me.skills.lesson25;

import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.dto.ProductDTO;
import teach.me.skills.pages.ProductsPage;

public class Lesson25 extends BaseTest {

    @Test
    public void MyTest(){
        ProductDTO productsDTO = new ProductDTO();
        String actualResult = productsDTO.getProductName();
        productsDTO.setProductName("test");

        Assert.assertEquals(actualResult, "test");
    }
}
