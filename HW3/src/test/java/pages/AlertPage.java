package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AlertPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By alertButton = By.xpath("//button[contains(@onclick,'promptbox')]");
    private By resultText = By.id("demo1");

    public AlertPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // NEW: method to open the page
    public void open() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    public void enterAlertText(String text) {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(alertButton));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

        button.click(); // click the button

        // Switch to alert
        driver.switchTo().alert().sendKeys(text);
        driver.switchTo().alert().accept();
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}
