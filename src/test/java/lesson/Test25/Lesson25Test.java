package lesson.Test25;

import DTO.ProductDTO;
import lombok.extern.log4j.Log4j2;
import org.testng.annotations.Test;

@Log4j2
public class Lesson25Test {

    @Test
    public void logTest() {
        log.trace("Самый детальный лог: вход в метод, каждый шаг цикла");
        log.debug("Отладочная информация: параметры запроса, промежуточные данные");
        log.info("Обычный ход работы: тест стартовал, пользователь авторизован");
        log.warn("Предупреждение: элемент не найден с первой попытки, делаем retry");
        log.error("Ошибка: не удалось получить ответ от АРІ или упала проверка");
        log.fatal("Критическая ошибка: невозможно продолжать выполнение прогона");

    }

    @Test
    public void productTest() {
        log.info("Создание объекта ProductDTO");
        ProductDTO productByBuildenr = ProductDTO.builder()
                .productName("Sauce labs backpaack")
                .productDescription("carry.allTheThings() with the sleek")
                .productPrice("29")
                .build();

    }
}
