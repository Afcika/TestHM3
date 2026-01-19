package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By submitBtn = By.id("submit");

    public FormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    public void fillForm(String fName, String lName, String mail) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(email).sendKeys(mail);
    }

    public void submit() {
        WebElement submit = driver.findElement(submitBtn);

        // Scroll into view + wait until clickable
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        wait.until(ExpectedConditions.elementToBeClickable(submit));

        submit.click();
    }
}
