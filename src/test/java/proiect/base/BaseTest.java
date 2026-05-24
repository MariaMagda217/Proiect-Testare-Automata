package proiect.base;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import proiect.config.TestConfig;
import proiect.utils.DriverFactory;

/**
 * Clasa de baza pentru testele UI. Inainte de fiecare test deschide un
* browser nou pe pagina de start, iar dupa fiecare test il inchide.
 */

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get(TestConfig.BASE_URL);
        Reporter.log("Setup: browser deschis pe " + TestConfig.BASE_URL, true);
    }

    @AfterMethod
    public void tearDown() {
        Reporter.log("Teardown: inchidere browser", true);
        DriverFactory.quitDriver();
    }
}
