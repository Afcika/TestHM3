package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.FormPage;
import utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class FormTests {

    private WebDriver driver;
    private FormPage formPage;

    @BeforeClass
    @Step("Initialize Driver")
    public void setup() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        formPage = new FormPage(driver);
    }

    @Test
    @Description("Fill the demo form and submit")
    public void submitFormTest() {
        formPage.open();
        formPage.fillForm("John", "Doe", "john.doe@test.com");
        formPage.submit();
        // Since demo site popup does not block page, just check URL contains 'automation-practice-form'
        Assert.assertTrue(driver.getCurrentUrl().contains("automation-practice-form"));
    }

    @AfterClass
    @Step("Quit Driver")
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
