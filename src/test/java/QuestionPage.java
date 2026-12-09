import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait; //

import java.time.Duration;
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

}