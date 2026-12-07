import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor; // Из шпаргалки (стр. 8)
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions; // Из шпаргалки (стр. 7)
import org.openqa.selenium.support.ui.WebDriverWait; // Из шпаргалки (стр. 6-7)

import java.time.Duration; // Для Duration.ofSeconds (стр. 7)
import java.util.List;

public class QuestionPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By accordionItems = By.className("accordion__item");
    private By accordionHeading = By.className("accordion__heading");
    private By accordionPanel = By.className("accordion__panel");

    public QuestionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickQuestion(int index) {
        List<WebElement> items = driver.findElements(accordionItems);

        if (index >= items.size()) {
            throw new IndexOutOfBoundsException("Элемента с индексом " + index + " нет. Всего: " + items.size());
        }

        WebElement item = items.get(index);
        WebElement heading = item.findElement(accordionHeading);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", heading);
        heading.click();
    }


    public String getAnswerText(int index) {
        List<WebElement> items = driver.findElements(accordionItems);
        WebElement item = items.get(index);
        WebElement panel = item.findElement(accordionPanel);

        wait.until(ExpectedConditions.visibilityOf(panel));

        return panel.findElement(By.tagName("p")).getText();
    }


    public void checkQuestion(int index, String expectedText) {
        clickQuestion(index);
        String actualText = getAnswerText(index);

        if (!actualText.trim().equals(expectedText.trim())) {
            throw new AssertionError("Текст ответа не совпадает.\n" +
                    "Ожидалось: '" + expectedText + "'\n" +
                    "Фактически: '" + actualText + "'");
        }
    }
}