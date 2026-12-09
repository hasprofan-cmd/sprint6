import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By scooterLogo = By.cssSelector("a.Header_LogoScooter__3lsAR");
   // private By yandexLogo = By.cssSelector("a.Header_LogoYandex__3TSOI");
    private By orderStatusButton = By.xpath("//button[text()='Статус заказа']");
    private By orderNumberInput = By.xpath("//input[@placeholder='Введите номер заказа']");
    private By searchButtonByStatus = By.xpath("//button[text()='Go!']"); // <-- ИСПРАВЛЕНО
    private By notFoundBlock = By.className("Track_NotFound__6oaoY");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }


    public void clickStatusOrder() {
        driver.findElement(orderStatusButton).click();
    }

    public void enterOrderNumber(String number) {
        driver.findElement(orderNumberInput).sendKeys(number);
    }

    public void clickButtonByStatus() {
        driver.findElement(searchButtonByStatus).click();
    }

    public boolean isOrderNotFoundDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notFoundBlock)).isDisplayed();
    }
}