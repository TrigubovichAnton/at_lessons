package teach.me.skills.ui.tests.lesson_25;

import lombok.extern.log4j.Log4j2;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.dto.ProductDTO;

import java.io.File;

@Log4j2
public class LombokTest {
    @Test
    public void logTest(){
        log.trace("trace");
        log.debug("debag");
        log.info("info");
        log.warn("warn");
        log.error("error");
        log.fatal("fatal");
    }

    @Test
    public void annotationsTest(){
        log.info("Создание объектов ProductDTO");
        ProductDTO productWithArgs = new ProductDTO("name", "desc", "123", new File(""));
        ProductDTO productWithoutArgs = new ProductDTO();
        ProductDTO productWithoutArgs2 = new ProductDTO();

        System.out.println(productWithArgs.equals(productWithoutArgs));

        //productWithoutArgs.setProductName("name");
        System.out.println(productWithoutArgs);

        ProductDTO productDTO = ProductDTO.builder()
                .productName("name")
                .productDescription("desc")
                .productPrice("333")
                .build();

        System.out.println(productWithoutArgs.hashCode());
        System.out.println(productWithoutArgs2.hashCode());
    }
}
