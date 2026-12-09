import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderFormValidationTest {

    private WebDriver driver;
    private OrderPage orderPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.education-services.ru/");
        orderPage = new OrderPage(driver);
        orderPage.removeAcceptCookies();
    }

    static Stream<Arguments> provideValidationData() {
        return Stream.of(
                Arguments.of("Имя", "Введите корректное имя"),
                Arguments.of("Фамилия", "Введите корректную фамилию"),
                Arguments.of("Адрес", "Введите корректный адрес"),//бага
                Arguments.of("Метро", "Выберите станцию"),
                Arguments.of("Телефон", "Введите корректный номер")
        );
    }


    @ParameterizedTest
    @MethodSource("provideValidationData")
    public void testEmptyFieldValidation(String fieldName, String errorText) {
        orderPage.clickNewOrder();
        orderPage.clickNext();
        By errorLocator = orderPage.getErrorLocator(errorText);
        assertTrue(orderPage.isErrorDisplayed(errorLocator),
                "Сообщение об ошибке для поля '" + fieldName + "' не отображается. Ожидался текст: " + errorText);
    }

    static Stream<Arguments> provideOrderData() {
        return Stream.of(
                Arguments.of("Егор", "Иванович", "Москва, улица Победы, дом 1", "Беговая", "88805553535",
                        "сутки", "чёрный жемчуг", "Хочу самокат!"),
                Arguments.of("Анна", "Петровна", "Санкт-Петербург, Невский проспект, 10", "Черкизовская", "89991234567",
                        "двое суток", "серая", "Побыстрее")
        );
    }


    @ParameterizedTest
    @MethodSource("provideOrderData")
    public void testSuccessfulOrderFormFill(String name, String surname, String address, String metro,
                                            String phone, String period, String color, String comment) {
        orderPage.clickNewOrder();
        orderPage.fillName(name);
        orderPage.fillSurname(surname);
        orderPage.fillAddress(address);
        orderPage.fillMetro(metro);
        orderPage.fillPhone(phone);
        orderPage.clickNext();

        orderPage.selectDay();
        orderPage.selectPeriod(period);
        orderPage.selectColor(color);
        orderPage.fillComment(comment);

        orderPage.clickFinalOrder();
        orderPage.clickSuccessOrder();
        assertTrue(orderPage.isSuccessMessageDisplayed(),
                "Заказ не был оформлен. Всплывающее окно с сообщением об успехе не появилось.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}