package lesson25test;

import lesson19test.BaseTest;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.example.bug.bug.dto.ProductDTO;
import org.testng.annotations.Test;
@Log4j2
public class Lesson25Test extends BaseTest {
    @Test
    public void test(){
       ProductDTO productDTO = ProductDTO.builder()
               .productName("name")
               .productPrice("2000")
               .productDescription("qwerty")
               .build();
       String x = productDTO.getProductName();
        System.out.println(x);
    }
    @Test
    public void logTest(){
        log.trace("Самый детальный лог: вход в метод, каждый шаг цикла");
        log.debug("Отладочная информация: параметры запроса, промежуточные данные");
        log.info("Обычный ход работы: тест стартовал, пользователь авторизован");
        log.warn("Предупреждение: элемент не найден с первой попытки, делаем retry");
        log.error("Ошибка: не удалось получить ответ от API или упала проверка");
        log.fatal("Критическая ошибка: невозможно продолжать выполнение прогона");
    }
}
