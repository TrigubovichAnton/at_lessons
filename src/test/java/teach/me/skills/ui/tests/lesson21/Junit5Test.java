//package teach.me.skills.lesson21;
//
//import org.junit.jupiter.api.*;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.Arguments;
//import org.junit.jupiter.params.provider.MethodSource;
//
//import java.time.Duration;
//import java.util.stream.Stream;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@DisplayName("Демонстрация возможностей JUnit 5")
//public class Junit5Test {
//
//    @BeforeAll
//    public static void initAll() {
//        System.out.println("JUnit 5: Выполняется один раз перед ВСЕМИ тестами класса");
//    }
//
//    @BeforeEach
//    public void init() {
//        System.out.println("JUnit 5: Выполняется перед КАЖДЫМ тестом");
//    }
//
//    @AfterEach
//    public void tearDown() {
//        System.out.println("JUnit 5: Выполняется после КАЖДОГО теста");
//    }
//
//    @AfterAll
//    public static void tearDownAll() {
//        System.out.println("JUnit 5: Выполняется один раз после ВСЕХ тестов класса");
//    }
//
//    @Test
//    @DisplayName("Простой тест с базовыми проверками")
//    public void standardTest() {
//        assertEquals(4, 2 + 2, "Сообщение при ошибке: 2 + 2 должно быть 4");
//        assertTrue(true);
//    }
//
//    @Test
//    @Disabled("Демонстрация отключенного теста")
//    public void skippedTest() {
//        // Этот тест не будет запущен
//    }
//
//    @Test
//    @Tag("functional")
//    @Tag("smoke")
//    public void taggedTest() {
//        System.out.println("JUnit 5: Тест с тегами (аналог групп в TestNG)");
//    }
//
//    @Test
//    @DisplayName("Тест на ожидание исключения")
//    public void exceptionTesting() {
//        Throwable exception = assertThrows(ArithmeticException.class, () -> {
//            int result = 1 / 0;
//        });
//        assertEquals("/ by zero", exception.getMessage());
//    }
//
//    @Test
//    @DisplayName("Тест с ограничением по времени (Таймаут)")
//    public void timeoutTesting() {
//        assertTimeout(Duration.ofMillis(100), () -> {
//            // Код должен выполниться быстрее 100 мс
//            Thread.sleep(10);
//        });
//    }
//
//    @RepeatedTest(value = 10, name = "Попытка {currentRepetition} из {totalRepetitions}")
//    void repeatedTest(RepetitionInfo repetitionInfo) {
//        System.out.println("Текущий шаг: " + repetitionInfo.getCurrentRepetition());
//    }
//
//    @ParameterizedTest
////    @ValueSource(strings = {"apple", "banana", "cherry"})
//    @MethodSource("dataProvider")
//    @DisplayName("Параметризованный тест")
//    public void parameterizedTest(String username, String password) {
////        assertNotNull(fruit);
//        System.out.println("JUnit 5: Параметр -> " + username);
//    }
//
//    public static Stream<Arguments> dataProvider() {
//        return Stream.of(
//                Arguments.of("username","password"),
//                Arguments.of("My text"),
//                Arguments.of("Data provider")
//        );
//    }
//}
