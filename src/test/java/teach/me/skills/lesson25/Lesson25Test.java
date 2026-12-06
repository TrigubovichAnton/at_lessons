package teach.me.skills.lesson25;

import lombok.*;
import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import teach.me.skills.pages.ProductDTO;

import java.io.File;

@Log4j2
public class Lesson25Test {

    @Test
    public void logTest() {
        log.trace("Самый детальный лог: вход в метод, каждый шаг цикла");
        log.debug("Отладочная информация: параметры запроса, промежуточные данные");
        log.info("Обычный ход работы: тест стартовал, пользователь авторизован");
        log.warn("Предупреждение: элемент не найден с первой попытки, делаем retry");
        log.error("Ошибка: не удалось получить ответ от API или упала проверка");
        log.fatal("Критическая ошибка: невозможно продолжить выполнение прогона");
    }

    @Test
    public void productTest() {
        ProductDTO productByBuilder = ProductDTO.builder()
                .productName("Sauce Labs Backpack")
                .productDescription("carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style wi...") // обрезано
                .productPrice("$29.99")
                .build();

        ProductDTO product = new ProductDTO("name", "desc", "prce", "butto", new File("ima")); // обрезано
        ProductDTO product1 = new ProductDTO("name", "desc", "prce", "butto", new File("ima")); // обрезано
        ProductDTO productNoArgs = new ProductDTO();
        System.out.println(productByBuilder);
        Assert.assertEquals(product, product1);
    }
}