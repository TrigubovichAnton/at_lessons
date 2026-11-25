package teach.me.skills.lesson25;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.dto.ProductDTO;

@Log4j2
public class Lesson25Test {

    @Test
    public void MyTest(){
        log.fatal("Самый детальный лог, каждый шаг");
        ProductDTO productsDTO = new ProductDTO();

        productsDTO.setProductName("test");
        String actualResult = productsDTO.getProductName();

        Assert.assertEquals(actualResult, "test1");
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
