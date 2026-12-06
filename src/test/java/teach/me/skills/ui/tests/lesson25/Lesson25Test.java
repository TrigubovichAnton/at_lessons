package teach.me.skills.ui.tests.lesson25;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.dto.ProductDTO;


@Log4j2
/**
 * Демонстрация log4j2 + простой тест DTO.
 *
 * ПРАВКА в MyTest: ожидаемое значение было "test1", а productsDTO.setProductName("test")...
 * устанавливает имя "test". Тест всегда падал "expected [test1] but found [test]".
 * Исправлено ожидание на Assert.assertEquals(actualResult, "test").
 */
public class Lesson25Test {

    @Test
    public void MyTest(){
        log.fatal("Самый детальный лог, каждый шаг");
        ProductDTO productsDTO = new ProductDTO();

        productsDTO.setProductName("test");
        String actualResult = productsDTO.getProductName();

        // ПРАВКА: ожидаемое значение было "test1", а установленное имя продукта — "test".
        // Тест всегда падал с "expected [test1] but found [test]". Исправлено ожидание на "test".
        Assert.assertEquals(actualResult, "test");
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
