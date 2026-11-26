package teach.me.skills.ui.tests.lesson25;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.dto.ProductDTO;

import java.io.File;
import java.util.List;

@Log4j2
public class Lesson25Test extends BaseTest {

    @Test
    public void logTest() {
        System.out.println(log.getLevel());
        log.trace("Самый детальный лог: вход в метод, каждый шаг цикла");
        log.debug("Отладочная информация: параметры запроса, промежуточные данные");
        log.info("Обычный ход работы: тест стартовал, пользователь авторизован");
        log.warn("Предупреждение: элемент не найден с первой попытки, делаем retry");
        log.error("Ошибка: не удалось получить ответ от API или упала проверка");
        log.fatal("Критическая ошибка: невозможно продолжать выполнение прогона");

        String name = "Anton";
        int count = 25;
        log.info("Этот тест спроектировал: {}", name);
        log.info("Это урок номер №{}, преподавателя {}", count, name);

        log.info("Начато создание объекта ProductDTO");
        ProductDTO productByBuilder = ProductDTO.builder()
                .productName("Sauce Labs Backpack")
                .productDescription("carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.")
                .productPrice("$29.99")
                .build();
        log.debug("Создан объект: {}", productByBuilder);

        List<String> names = List.of("Anton", "Andrew", "Alina");
        log.info("Список имён: {}", names);
    }


    @Test
    public void productTest() {
        log.info("Создание объекта ProductDTO");
        ProductDTO productByBuilder = ProductDTO.builder()
                .productName("Sauce Labs Backpack")
                .productDescription("carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.")
                .productPrice("$29.99")
                .build();

        ProductDTO product = new ProductDTO("name", "desc", "prce", "button", new File(""));
        ProductDTO product1 = new ProductDTO("name", "desc", "prce", "button", new File(""));
        ProductDTO productNoArgs = new ProductDTO();
        System.out.println(productByBuilder);
        Assert.assertEquals(product, product1);

//        @Getter
//        @Setter
//        @ToString
//        @EqualsAndHashCode
//        @Data
//
//        @AllArgsConstructor
//        @NoArgsConstructor
//        @Builder
    }

    @Test
    public void allureScreenTest() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        Assert.assertTrue(false);
//        @Listeners(AllureTestNgListener.class)
    }
}
