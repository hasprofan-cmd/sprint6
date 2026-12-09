import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class OrderPage {

    private WebDriver driver;
    private WebDriverWait wait;


    private By buttonNewOrder = By.xpath("//button[text()='Заказать']");
    private By nameField = By.xpath("//input[@placeholder='* Имя']");
    private By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[text()='Далее']");
    private By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By periodField = By.className("Dropdown-placeholder");
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By finalOrderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");
    private By successOrderButton = By.xpath("//div[contains(@class, 'Modal')]//button[text()='Да']");
    private By acceptCookiesButton = By.xpath("//div[contains(@class, 'App_CookieConsent')]//button[contains(text(), 'Хорошо')]");


    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void removeAcceptCookies() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelector('.App_CookieConsent__1yUIN').remove();"
        );
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }


    public boolean isErrorDisplayed(By errorLocator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator)).isDisplayed();
    }

    public By getErrorLocator(String errorText) {
        return By.xpath("//div[contains(text(), '" + errorText + "')]");
    }

    public void fillName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void fillSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    public void fillAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    public void fillMetro(String metro) {
        driver.findElement(metroField).click();
        By metroOption = By.xpath("//div[@class='select-search__select']//div[text()='" + metro + "']");
        wait.until(ExpectedConditions.elementToBeClickable(metroOption)).click();
    }

    public void fillPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void selectDay() {
        driver.findElement(dateField).click();
        selectToday();
    }

    private void selectToday() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-е MMMM yyyy", new Locale("ru"));
        String ariaLabelPart = today.format(formatter);
        By dateCell = By.xpath("//div[contains(@aria-label, '" + ariaLabelPart + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(dateCell)).click();
    }

    public void selectPeriod(String period) {
        driver.findElement(periodField).click();
        By userPeriod = By.xpath("//div[@class='Dropdown-option' and text()='" + period + "']");
        wait.until(ExpectedConditions.elementToBeClickable(userPeriod)).click();
    }

    public void selectColor(String color) {
        By colorField = By.xpath("//label[contains(text(), '" + color + "')]");
        driver.findElement(colorField).click();
    }

    public void fillComment(String text) {
        driver.findElement(commentField).sendKeys(text);
    }

    public void clickFinalOrder() {
        driver.findElement(finalOrderButton).click();
    }

    public void clickSuccessOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(successOrderButton)).click();
    }

    public void clickNewOrder() {
        driver.findElement(buttonNewOrder).click();
    }


    private By successMessage = By.xpath("//div[contains(text(), 'Заказ оформлен')]");

    public boolean isSuccessMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }
}

