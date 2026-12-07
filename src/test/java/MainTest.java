import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.education-services.ru/"); // Открываем главную

        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Проверка статуса заказа с несуществующим номером")
    void testInvalidOrderStatus() {
        mainPage.clickStatusOrder();
        mainPage.enterOrderNumber("2");
        mainPage.clickButtonByStatus();
        assertTrue(mainPage.isOrderNotFoundDisplayed(), "Картинки 'Такого заказа нет' не отобразилась");
    }

    @Test
    @DisplayName("Клик по логотипу Самоката ведет на главную")
    void testScooterLogo() {
        mainPage.clickScooterLogo();
        assertTrue(driver.getCurrentUrl().contains("qa-scooter.education-services.ru"));
    }


    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}