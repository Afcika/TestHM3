package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.AlertPage;
import utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class AlertTests {

    private WebDriver driver;
    private AlertPage alertPage;

    @BeforeClass
    @Step("Initialize WebDriver")
    public void setup() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        alertPage = new AlertPage(driver);
    }

    @Test(description = "Handle alert with text input")
    @Description("Open alert page, enter text into alert prompt, accept it, and verify result")
    public void alertTest() {
        alertPage.open(); // Navigate to alert page
        String name = "John Doe";

        // Step inside Allure
        enterTextInAlert(name);

        String result = alertPage.getResultText();
        Assert.assertTrue(result.contains(name), "Result should contain the input name");
    }

    @Step("Enter '{name}' in alert and accept")
    private void enterTextInAlert(String name) {
        alertPage.enterAlertText(name); // safely handles scrolling and clicking inside page object
    }

    @AfterClass
    @Step("Quit WebDriver")
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
